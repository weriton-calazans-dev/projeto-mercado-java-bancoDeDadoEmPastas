package mercado.dao.repository;

import mercado.interfaces.proprietario.InterGerenciadorDeDadosDAO;
import mercado.interfaces.proprietario.InterProprietarioDAO;
import mercado.model.entities.Proprietario;
import mercado.util.CaminhosDados;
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
                   "Nome;CPF;Nome da Loja;Endereço da Loja;Senha" + System.lineSeparator(),
                   caminhoArquivoProprietarios
            );

           // Escreve o cabeçalho do CSV de clientes da loja
           gerenciadorDeDadosDAO.escritaDaPrimeiraLinha(
                   gerenciadorDeDadosDAO.verificadorCaminhoExiste(caminhoPastaProprietario.resolve(CaminhosDados.arquivoClienteCsv)),
                   "Código Cliente;Nome do Cliente;Número do Celular",
                   caminhoPastaProprietario.resolve(CaminhosDados.arquivoClienteCsv)
           );

           // Escreve o cabeçalho do CSV de vendas da loja
           gerenciadorDeDadosDAO.escritaDaPrimeiraLinha(
                   gerenciadorDeDadosDAO.verificadorCaminhoExiste(caminhoPastaProprietario.resolve(CaminhosDados.arquivoClienteCsv)),
                   "Código De Barra;Nome do Produto;Preço De Venda;Quantidade Vendida",
                   caminhoPastaProprietario.resolve(CaminhosDados.arquivoVendasCsv)
           );

           // Escreve o cabeçalho do CSV de produtos da loja
           gerenciadorDeDadosDAO.escritaDaPrimeiraLinha(
                   gerenciadorDeDadosDAO.verificadorCaminhoExiste(caminhoPastaProprietario.resolve(CaminhosDados.arquivoClienteCsv)),
                   "Data de Validade;Código De Barra;Nome do Produto;Preço De Venda;Quantidade Pacotes Entrada;Preço Da Compra",
                   caminhoPastaProprietario.resolve(CaminhosDados.arquivoProduto)
           );

           // Monta a linha delimitada por ponto e vírgula (;) com os dados do proprietário
           String linhaProprietario = System.lineSeparator() + String.join(";",
                   proprietario.getNomeProprietario(),
                   String.valueOf(proprietario.getCpf()),
                   proprietario.getNomeDaLoja(),
                   proprietario.getEnderecoDaLoja(),
                   String.valueOf(proprietario.getSenha())
           );

           // Grava a linha no CSV de proprietários
           gerenciadorDeDadosDAO.escreverArquivoCsv(linhaProprietario,caminhoArquivoProprietarios);

       } catch (Exception e) {
           // Encapsula qualquer exceção ocorrida durante o processo em uma RuntimeException
           throw new RuntimeException(e);
       }


       /* //caminho do diretorio/pasta
        Path caminhoDoProprietario = CaminhosDados.caminho.resolve(proprietario.getNomeProprietario());

        try {
            //pagando apenas a pasta pai
           // Path pasta = caminho.getParent();

            //verificando se o caminho não existe e a pasta pai não existe
            //a variável ArquivoCadasreoProprietariosCSV e o caminho da pasta util
            if (CaminhosDados.caminho.resolve(CaminhosDados.arquivoCadastroProprietariosCsv) != null && Files.notExists(caminhoDoProprietario)){
                //criando a pasta pai se as condições do if for verdadeira
                Files.createDirectories(CaminhosDados.caminho.resolve(CaminhosDados.arquivoCadastroProprietariosCsv));
            }
            boolean arquivoProprietarioExiste = Files.exists(caminhoDoProprietario);

            //verificado se a pasta com o nome do proprietario existe
            if(Files.notExists(caminhoDoProprietario)){
                //criando a pasta com o nome do proprietario e os arquivos dentro da pasta do proprietario
                Files.createDirectories(caminhoDoProprietario);
                Files.createFile(caminhoDoProprietario.resolve(CaminhosDados.arquivoClienteCsv));
                Files.createFile(caminhoDoProprietario.resolve(CaminhosDados.arquivoProduto));
                Files.createFile(caminhoDoProprietario.resolve(CaminhosDados.arquivoVendasCsv));
            }

            //escrevendo a primeira linha do arquivo cliente dentro da pasta do proprietario
            try (BufferedWriter escrever = Files.newBufferedWriter(
                                                                    caminhoDoProprietario.resolve(CaminhosDados.arquivoClienteCsv),
                                                                    StandardCharsets.UTF_8,
                                                                    StandardOpenOption.APPEND)){
                if (!arquivoProprietarioExiste) {
                    escrever.write("Código Cliente;Nome do Cliente;Número do Celular");
                }
            }
            catch (DominiDeExceptions | IOException e){
                throw new RuntimeException("Erro ao escrever a primeira linha do arquivo cliente: "+ e.getMessage() + e.getStackTrace());
            }

            //escrevendo a primeira linha do arquivo produto dentro da pasta do proprietario
            try (BufferedWriter escrever = Files.newBufferedWriter(
                                                                    caminhoDoProprietario.resolve(CaminhosDados.arquivoProduto),
                                                                    StandardCharsets.UTF_8,
                                                                    StandardOpenOption.APPEND)){
                if (!arquivoProprietarioExiste) {
                escrever.write("Data de Validade;Código De Barra;Nome do Produto;Preço De Venda;Quantidade Pacotes Entrada;Preço Da Compra");
                }
            }
            catch (DominiDeExceptions | IOException e){
                throw new RuntimeException("Erro ao escrever a primeira linha do arquivo cliente: "+ e.getMessage() + e.getStackTrace());
            }

            //escrevendo a primeira linha do arquivo vendas dentro da pasta do proprietario
            try (BufferedWriter escrever = Files.newBufferedWriter(
                                                                    caminhoDoProprietario.resolve(CaminhosDados.arquivoVendasCsv),
                                                                    StandardCharsets.UTF_8,
                                                                    StandardOpenOption.APPEND)){
                if (!arquivoProprietarioExiste) {
                escrever.write("Código De Barra;Nome do Produto;Preço De Venda;Quantidade Vendida");
                }
            }
            catch (DominiDeExceptions | IOException e){
                throw new RuntimeException("Erro ao escrever a primeira linha do arquivo cliente: "+ e.getMessage() + e.getStackTrace());
            }


            //verificando se o arquivo.csv já foi criado
            boolean arquivoExiste = Files.exists(CaminhosDados.caminho.resolve(CaminhosDados.arquivoCadastroProprietariosCsv));

            //abrindo a configuração para escrever no arquivo.csv
            try (BufferedWriter escrever = Files.newBufferedWriter(
                                                                    CaminhosDados.caminho.resolve(CaminhosDados.arquivoCadastroProprietariosCsv),//mostrando o caminho para o arquivo.csv
                                                                    StandardCharsets.UTF_8,//habilitando os caracteres especiais
                                                                    StandardOpenOption.CREATE,//criando o arquivo.csv se não existir
                                                                    StandardOpenOption.APPEND)){//escrevendo no final da linha do arquivo

                //verificando se o arquivo foi criado agora para colocar o cabeçalho
                if(!arquivoExiste){
                    escrever.write("Nome;CPF;Nome da Loja;Endereço da Loja;Senha");
                    escrever.newLine();
                }

                //formando o objeto Proprietário em uma linha de string e separando cada atributos com (;)
                //Para inserir no arquivo.csv nas colunas certas
                String linhaProprietario = String.join(";",
                        proprietario.getNomeProprietario(),
                        String.valueOf(proprietario.getCpf()),
                        proprietario.getNomeDaLoja(),
                        proprietario.getEnderecoDaLoja(),
                        String.valueOf(proprietario.getSenha()));

                //escrevendo uma linha do arquivo.csv
                escrever.write(linhaProprietario);

                //após a finalização da escrita pular para próxima linha
                escrever.newLine();

            }

        } //agrupando exceção do java com a exceção personalizada
        catch (DominiDeExceptions | IOException e) {
            throw new RuntimeException("Erro ao cadastra o proprietário no sistema");
        }*/
    }

    @Override
    public void acessarMercado() {

    }
}
