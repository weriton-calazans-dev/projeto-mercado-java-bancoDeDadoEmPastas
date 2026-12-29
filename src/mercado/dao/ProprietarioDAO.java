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
import java.util.stream.Collectors;
import java.util.stream.Stream;

// Implementa a persistência de dados do proprietário e a estrutura inicial de pastas/arquivos CSV
public class ProprietarioDAO implements InterProprietarioDAO {

    // Dependência da abstração que executa operações de diretórios e arquivos
    private InterGerenciadorDeDadosDAO interGerenciadorDeDadosDAO;

    // Injeta o gerenciador de dados via construtor
    public ProprietarioDAO(InterGerenciadorDeDadosDAO interGerenciadorDeDadosDAO) {
        this.interGerenciadorDeDadosDAO = interGerenciadorDeDadosDAO;
    }

    // Cria a pasta do proprietário, os arquivos CSV do mercado e grava o registro do proprietário
    @Override
    public void executarProprietario(Proprietario proprietario) {
        // Caminho da subpasta individual do proprietário dentro do diretório base de dados
        Path caminhoPastaProprietario = CaminhosDados.caminho.resolve(+proprietario.getId() + "_" + proprietario.getNomeProprietario());
        Path caminhoArquivoProprietarios = CaminhosDados.caminho.resolve(CaminhosDados.arquivoCadastroProprietariosCsv);

        try {

            // Se a pasta do proprietário ainda não existe, cria o diretório e os CSVs específicos dele
            if (interGerenciadorDeDadosDAO.verificadorCaminhoNaoExiste(caminhoPastaProprietario)) {

                interGerenciadorDeDadosDAO.criarPasta(caminhoPastaProprietario);
                interGerenciadorDeDadosDAO.criarArquivoCsv(caminhoPastaProprietario.resolve(CaminhosDados.arquivoClienteCsv));
                interGerenciadorDeDadosDAO.criarArquivoCsv(caminhoPastaProprietario.resolve(CaminhosDados.arquivoVendasCsv));
                interGerenciadorDeDadosDAO.criarArquivoCsv(caminhoPastaProprietario.resolve(CaminhosDados.arquivoProdutoCsv));
            }

            // Escreve o cabeçalho no CSV geral de proprietários apenas se o arquivo ainda não existir
            interGerenciadorDeDadosDAO.escritaDaPrimeiraLinha(
                    interGerenciadorDeDadosDAO.verificadorCaminhoNaoExiste(caminhoArquivoProprietarios),
                    "id;Nome;CPF;Senha;Endereço da Loja;Nome da Loja",
                    caminhoArquivoProprietarios
            );

            // Escreve o cabeçalho do CSV de clientes da loja
            interGerenciadorDeDadosDAO.escritaDaPrimeiraLinha(
                    interGerenciadorDeDadosDAO.verificadorCaminhoNaoExiste(caminhoPastaProprietario.resolve(CaminhosDados.arquivoClienteCsv)),
                    "Código Cliente;Nome do Cliente;Número do Celular",
                    caminhoPastaProprietario.resolve(CaminhosDados.arquivoClienteCsv)
            );

            // Escreve o cabeçalho do CSV de produtos da loja
            interGerenciadorDeDadosDAO.escritaDaPrimeiraLinha(
                    interGerenciadorDeDadosDAO.verificadorCaminhoNaoExiste(caminhoPastaProprietario.resolve(CaminhosDados.arquivoProdutoCsv)),
                    "Data de Validade;Código De Barra;Nome do Produto;Preço De Venda;Quantidade Pacotes Entrada;Preço Da Compra;Categoria",
                    caminhoPastaProprietario.resolve(CaminhosDados.arquivoProdutoCsv)
            );

            // Escreve o cabeçalho do CSV de vendas da loja
            interGerenciadorDeDadosDAO.escritaDaPrimeiraLinha(
                    interGerenciadorDeDadosDAO.verificadorCaminhoNaoExiste(caminhoPastaProprietario.resolve(CaminhosDados.arquivoVendasCsv)),
                    "Código De Barra;Nome do Produto;Preço De Venda;Quantidade Vendida",
                    caminhoPastaProprietario.resolve(CaminhosDados.arquivoVendasCsv)
            );

            // Monta a linha delimitada por ponto e vírgula (;) com os dados do proprietário e senha em hash
            String linhaProprietario = String.join(";",
                    String.valueOf(proprietario.getId()),
                    proprietario.getNomeProprietario(),
                    proprietario.getCpf(),
                    Codificador.codificaSenha(String.valueOf(proprietario.getSenha())),
                    proprietario.getEnderecoDaLoja(),
                    proprietario.getNomeDaLoja()
            );

            // Grava a linha no CSV de proprietários
            interGerenciadorDeDadosDAO.escreverArquivoCsv(linhaProprietario, caminhoArquivoProprietarios);

        } catch (Exception e) {
            // Encapsula qualquer exceção ocorrida durante o processo em uma RuntimeException
            throw new RuntimeException(e);
        }

    }

    // Lê o CSV de proprietários (ignorando o cabeçalho) e converte cada linha em entidade Proprietario
    @Override
    public List<Proprietario> listaProprietario(Path caminho) {

        try (Stream<String> linhas = Files.lines(caminho, StandardCharsets.UTF_8)) {

            return linhas.skip(1)
                    .map(String::strip)
                    .filter(linha -> !linha.isBlank())
                    .map(linha -> linha.split(";"))
                    .filter(linha -> linha.length > 0)
                    .map(linha -> FabricaObj.proprietarioObj(
                            Integer.valueOf(linha[0]), linha[1], linha[2], linha[3], linha[4], linha[5]))
                    .collect(Collectors.toList());

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
