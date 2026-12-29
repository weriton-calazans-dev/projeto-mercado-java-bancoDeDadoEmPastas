package mercado.util;

import java.nio.file.Path;

// Classe utilitária que centraliza os caminhos base e nomes de arquivos CSV usados na persistência
public class CaminhosDados {

    // Diretório raiz onde os dados/arquivos do sistema serão armazenados
    public final static Path caminho = Path.of("dados");

    // Nome/caminho relativo do arquivo CSV de cadastro de proprietários
    public final static Path arquivoCadastroProprietariosCsv = Path.of("arquivoProprietarios.csv");

    // Nome/caminho relativo do arquivo CSV de clientes
    public final static Path arquivoClienteCsv = Path.of("Cliente.csv");

    // Nome/caminho relativo do arquivo CSV de produtos
    public final static Path arquivoProdutoCsv = Path.of("Produto.csv");

    // Nome/caminho relativo do arquivo CSV de vendas
    public final static Path arquivoVendasCsv = Path.of("Vendas.csv");

    // Caminho do CSV base com produtos prontos para popular ambientes de teste
    public final static Path arquivoProdutoProntoCsv = Path.of("src","mercado", "util","ProdutosPronto.csv");
}
