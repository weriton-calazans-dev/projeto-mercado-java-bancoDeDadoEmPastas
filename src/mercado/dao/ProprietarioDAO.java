package mercado.dao;

import mercado.interfaces.InterGerenciadorDeDadosDAO;
import mercado.interfaces.proprietario.InterProprietarioDAO;
import mercado.model.entities.Proprietario;
import mercado.util.CaminhosDados;
import mercado.util.Codificador;
import java.nio.file.Path;

// Implementa a persistência de dados do proprietário e a estrutura inicial de pastas/arquivos CSV
public class ProprietarioDAO implements InterProprietarioDAO {

    // Dependência da abstração que executa operações de diretórios e arquivos
    private InterGerenciadorDeDadosDAO gerenciadorDeDadosDAO;

    // Injeta o gerenciador de dados via construtor
    public ProprietarioDAO(InterGerenciadorDeDadosDAO gerenciadorDeDadosDAO){
        this.gerenciadorDeDadosDAO = gerenciadorDeDadosDAO;
    }

    // Cria a pasta do proprietário, os arquivos CSV do mercado e grava o registro do proprietário
    @Override
    public void cadastraProprietario(Proprietario proprietario){

        // Caminho da subpasta individual do proprietário dentro do diretório base de dados
        Path caminhoPastaProprietario = CaminhosDados.caminho.resolve(proprietario.getNomeProprietario());
        Path caminhoArquivoProprietarios = CaminhosDados.caminho.resolve(CaminhosDados.arquivoCadastroProprietariosCsv);

       try {

           // Se a pasta do proprietário ainda não existe, cria o diretório e os CSVs específicos dele
            if (gerenciadorDeDadosDAO.verificadorCaminhoNaoExiste(caminhoPastaProprietario)){

                gerenciadorDeDadosDAO.criarPasta(caminhoPastaProprietario);
                gerenciadorDeDadosDAO.criarArquivoCsv(caminhoPastaProprietario.resolve(CaminhosDados.arquivoClienteCsv));
                gerenciadorDeDadosDAO.criarArquivoCsv(caminhoPastaProprietario.resolve(CaminhosDados.arquivoVendasCsv));
                gerenciadorDeDadosDAO.criarArquivoCsv(caminhoPastaProprietario.resolve(CaminhosDados.arquivoProduto));
            }

           // Escreve o cabeçalho no CSV geral de proprietários apenas se o arquivo ainda não existir
            gerenciadorDeDadosDAO.escritaDaPrimeiraLinha(
                   gerenciadorDeDadosDAO.verificadorCaminhoNaoExiste(caminhoArquivoProprietarios),
                   "id;Nome;CPF;Senha;Endereço da Loja;Nome da Loja" + System.lineSeparator(),
                   caminhoArquivoProprietarios
            );

           // Escreve o cabeçalho do CSV de clientes da loja
           gerenciadorDeDadosDAO.escritaDaPrimeiraLinha(
                   gerenciadorDeDadosDAO.verificadorCaminhoExiste(caminhoPastaProprietario.resolve(CaminhosDados.arquivoClienteCsv)),
                   "Código Cliente;Nome do Cliente;Número do Celular" + System.lineSeparator(),
                   caminhoPastaProprietario.resolve(CaminhosDados.arquivoClienteCsv)
           );

           // Escreve o cabeçalho do CSV de vendas da loja
           gerenciadorDeDadosDAO.escritaDaPrimeiraLinha(
                   gerenciadorDeDadosDAO.verificadorCaminhoExiste(caminhoPastaProprietario.resolve(CaminhosDados.arquivoProduto)),
                   "Código De Barra;Nome do Produto;Preço De Venda;Quantidade Vendida" + System.lineSeparator(),
                   caminhoPastaProprietario.resolve(CaminhosDados.arquivoProduto)
           );

           // Escreve o cabeçalho do CSV de produtos da loja
           gerenciadorDeDadosDAO.escritaDaPrimeiraLinha(
                   gerenciadorDeDadosDAO.verificadorCaminhoExiste(caminhoPastaProprietario.resolve(CaminhosDados.arquivoVendasCsv)),
                   "Data de Validade;Código De Barra;Nome do Produto;Preço De Venda;Quantidade Pacotes Entrada;Preço Da Compra" + System.lineSeparator(),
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
           gerenciadorDeDadosDAO.escreverArquivoCsv(linhaProprietario,caminhoArquivoProprietarios);

       } catch (Exception e) {
           // Encapsula qualquer exceção ocorrida durante o processo em uma RuntimeException
           throw new RuntimeException(e);
       }

    }

    @Override
    public void acessarMercado() {

    }
}
