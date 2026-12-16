package mercado.dao;

import mercado.fabrica.FabricaObj;
import mercado.interfaces.InterGerenciadorDeDadosDAO;
import mercado.interfaces.proprietario.InterProprietarioDAO;
import mercado.model.entities.Proprietario;
import mercado.util.CaminhosDados;
import mercado.util.Codificador;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

// Implementa a persistência de dados do proprietário e a estrutura inicial de pastas/arquivos CSV
public class ProprietarioDAO implements InterProprietarioDAO {

    // Dependência da abstração que executa operações de diretórios e arquivos
    private InterGerenciadorDeDadosDAO interGerenciadorDeDadosDAO;

    // Injeta o gerenciador de dados via construtor
    public ProprietarioDAO(InterGerenciadorDeDadosDAO interGerenciadorDeDadosDAO){
        this.interGerenciadorDeDadosDAO = interGerenciadorDeDadosDAO;
    }

    // Cria a pasta do proprietário, os arquivos CSV do mercado e grava o registro do proprietário
    @Override
    public void executarProprietario(Proprietario proprietario){

        // Caminho da subpasta individual do proprietário dentro do diretório base de dados
        Path caminhoPastaProprietario = CaminhosDados.caminho.resolve(+ proprietario.getId() + "_" + proprietario.getNomeProprietario());
        Path caminhoArquivoProprietarios = CaminhosDados.caminho.resolve(CaminhosDados.arquivoCadastroProprietariosCsv);

       try {

           // Se a pasta do proprietário ainda não existe, cria o diretório e os CSVs específicos dele
            if (interGerenciadorDeDadosDAO.verificadorCaminhoNaoExiste(caminhoPastaProprietario)){

                interGerenciadorDeDadosDAO.criarPasta(caminhoPastaProprietario);
                interGerenciadorDeDadosDAO.criarArquivoCsv(caminhoPastaProprietario.resolve(CaminhosDados.arquivoClienteCsv));
                interGerenciadorDeDadosDAO.criarArquivoCsv(caminhoPastaProprietario.resolve(CaminhosDados.arquivoVendasCsv));
                interGerenciadorDeDadosDAO.criarArquivoCsv(caminhoPastaProprietario.resolve(CaminhosDados.arquivoProdutoCsv));
            }

           // Escreve o cabeçalho no CSV geral de proprietários apenas se o arquivo ainda não existir
           interGerenciadorDeDadosDAO.escritaDaPrimeiraLinha(
                   interGerenciadorDeDadosDAO.verificadorCaminhoNaoExiste(caminhoArquivoProprietarios),
                   "id;Nome;CPF;Senha;Endereço da Loja;Nome da Loja" + System.lineSeparator(),
                   caminhoArquivoProprietarios
            );

           // Escreve o cabeçalho do CSV de clientes da loja
           interGerenciadorDeDadosDAO.escritaDaPrimeiraLinha(
                   interGerenciadorDeDadosDAO.verificadorCaminhoExiste(caminhoPastaProprietario.resolve(CaminhosDados.arquivoClienteCsv)),
                   "Código Cliente;Nome do Cliente;Número do Celular" + System.lineSeparator(),
                   caminhoPastaProprietario.resolve(CaminhosDados.arquivoClienteCsv)
           );

           // Escreve o cabeçalho do CSV de produtos da loja
           interGerenciadorDeDadosDAO.escritaDaPrimeiraLinha(
                   interGerenciadorDeDadosDAO.verificadorCaminhoExiste(caminhoPastaProprietario.resolve(CaminhosDados.arquivoProdutoCsv)),
                   "Data de Validade;Código De Barra;Nome do Produto;Preço De Venda;Quantidade Pacotes Entrada;Preço Da Compra;Categoria" + System.lineSeparator(),
                   caminhoPastaProprietario.resolve(CaminhosDados.arquivoProdutoCsv)
           );

           // Escreve o cabeçalho do CSV de vendas da loja
           interGerenciadorDeDadosDAO.escritaDaPrimeiraLinha(
                   interGerenciadorDeDadosDAO.verificadorCaminhoExiste(caminhoPastaProprietario.resolve(CaminhosDados.arquivoVendasCsv)),
                   "Código De Barra;Nome do Produto;Preço De Venda;Quantidade Vendida" + System.lineSeparator(),
                   caminhoPastaProprietario.resolve(CaminhosDados.arquivoVendasCsv)
           );

           // Monta a linha delimitada por ponto e vírgula (;) com os dados do proprietário
           String linhaProprietario = String.join(";",
                   String.valueOf(proprietario.getId()),
                   proprietario.getNomeProprietario(),
                   proprietario.getCpf(),
                   Codificador.codificaSenha(String.valueOf(proprietario.getSenha())),
                   proprietario.getEnderecoDaLoja(),
                   proprietario.getNomeDaLoja()
           ) + System.lineSeparator();

           // Grava a linha no CSV de proprietários
           interGerenciadorDeDadosDAO.escreverArquivoCsv(linhaProprietario,caminhoArquivoProprietarios);

       } catch (Exception e) {
           // Encapsula qualquer exceção ocorrida durante o processo em uma RuntimeException
           throw new RuntimeException(e);
       }

    }

    // Instancia a entidade Proprietario e delega a persistência ao DAO
    @Override
    public void cadastraProprietario(Integer id, String nome,String cpf,String senha,String enderecoDaLoja,String nomeDaLoja){
        try {
            Path caminho = CaminhosDados.caminho.resolve(CaminhosDados.arquivoCadastroProprietariosCsv);
            if(interGerenciadorDeDadosDAO.verificadorCaminhoExiste(caminho)){

                try(Stream<String> linhas = Files.lines(caminho, StandardCharsets.UTF_8)){

                    List<Proprietario> listProprietario = linhas.skip(1)
                            .filter(linha -> !linha.isBlank())
                            .map(linha -> linha.split(";"))
                            .filter(linha -> linha.length > 0)
                            .map(linha -> FabricaObj.proprietarioObj(Integer.valueOf(linha[0]),linha[1],linha[2],linha[3],linha[4],linha[5]))
                            .toList();
                    Integer numeroIdNovo = listProprietario.stream()
                            .reduce((n1,n2) -> n2)
                            .map(Proprietario::getId)
                            .orElse(0) + 1;

                    // Envia a entidade para ser salva na camada de dados
                    executarProprietario( FabricaObj.proprietarioObj(numeroIdNovo, nome ,cpf ,senha ,enderecoDaLoja ,nomeDaLoja));

                }
                catch (IOException e){
                    throw new RuntimeException(e);
                }
            } else {
                executarProprietario( FabricaObj.proprietarioObj(1, nome ,cpf ,senha ,enderecoDaLoja ,nomeDaLoja));
            }

        } catch (RuntimeException e) {
            // Relança uma nova RuntimeException mantendo a mensagem original
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    @Override
    public boolean verificacaoDeCadastroExiste(Proprietario proprietario) {

        Path caminho = CaminhosDados.caminho.resolve(CaminhosDados.arquivoCadastroProprietariosCsv);

        if(interGerenciadorDeDadosDAO.verificadorCaminhoExiste(caminho)){

            try (Stream<String> linhas = Files.lines(caminho, StandardCharsets.UTF_8)){

                return linhas.skip(1)
                        .filter(linha -> !linha.isBlank())
                        .map(linha -> linha.split(";"))
                        .filter(linha -> linha.length > 0)
                        .map(linha -> FabricaObj.proprietarioObj(
                                Integer.valueOf(linha[0]),linha[1],linha[2],linha[3],linha[4],linha[5]))
                        .anyMatch(linha ->linha.getCpf().equals(proprietario.getCpf()));

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        return false;
    }

    @Override
    public Optional<Proprietario> acessarMercado(String cpf, String senha) {

        Path caminho = CaminhosDados.caminho.resolve(CaminhosDados.arquivoCadastroProprietariosCsv);

        if(interGerenciadorDeDadosDAO.verificadorCaminhoExiste(caminho)){

            try (Stream<String> linhas = Files.lines(caminho, StandardCharsets.UTF_8)){

                return linhas.skip(1)
                        .filter(linha -> !linha.isBlank())
                        .map(linha -> linha.split(";"))
                        .filter(linha -> linha.length > 0)
                        .map(linha -> FabricaObj.proprietarioObj(
                                Integer.valueOf(linha[0]),linha[1],linha[2],linha[3],linha[4],linha[5]))
                        .filter(linha -> linha.getCpf().equals(cpf))
                        .filter(linha -> Codificador.verificaSenha(senha,linha.getSenha()))
                        .findFirst();

            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        return null;
    }

    public void adicionarProdutoExistente(String nomeDaPasta){
        Path caminho = CaminhosDados.arquivoProdutoProntoCsv;

        if(interGerenciadorDeDadosDAO.verificadorCaminhoExiste(caminho)){

            if (interGerenciadorDeDadosDAO.verificadorCaminhoExiste(
                    CaminhosDados.caminho.resolve(nomeDaPasta).resolve(CaminhosDados.arquivoProdutoCsv))) {

                try (Stream<String> linhas = Files.lines(CaminhosDados.arquivoProdutoProntoCsv,StandardCharsets.UTF_8)) {
                     linhas.forEach(linha -> interGerenciadorDeDadosDAO.escreverArquivoCsv(linha,
                            CaminhosDados.caminho.resolve(nomeDaPasta).resolve(CaminhosDados.arquivoProdutoCsv)));


                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            }
        }
    }

    public void adicionarProduto(String linhaProdutoCsv,Optional<Proprietario> proprietario){

        String idProprietario = String.valueOf(proprietario.get().getId());
        String nomeProprietario = proprietario.get().getNomeProprietario();

        Path caminho = CaminhosDados.caminho.resolve(idProprietario + "_" + nomeProprietario).resolve(CaminhosDados.arquivoProdutoCsv);
        if(interGerenciadorDeDadosDAO.verificadorCaminhoExiste(caminho)){
            try {
                interGerenciadorDeDadosDAO.escreverArquivoCsv(linhaProdutoCsv,caminho);

            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }
}
