package mercado.dao;

import mercado.interfaces.InterGerenciadorDeDadosDAO;
import mercado.interfaces.produto.InterProdutoDao;
import mercado.model.entities.EntradaDeMercadoria;
import mercado.util.CaminhosDados;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

// Implementa a persistência de produtos e movimentações de estoque em CSV
public class ProdutoDAO implements InterProdutoDao {

    // Dependência para operações de leitura, escrita e substituição de arquivos
    private InterGerenciadorDeDadosDAO interGerenciadorDeDadosDAO;

    // Injeta o gerenciador de dados via construtor
    public ProdutoDAO(InterGerenciadorDeDadosDAO interGerenciadorDeDadosDAO) {
        this.interGerenciadorDeDadosDAO = interGerenciadorDeDadosDAO;
    }

    // Grava um novo produto ou reescreve o CSV de estoque usando um arquivo temporário
    public void cadastraProduto(Path caminho, List<EntradaDeMercadoria> listaNova, EntradaDeMercadoria entradaDeMercadoria) {

        if (listaNova.size() <= 0) {
            // Quando não há lista consolidada para reescrita, apenas acrescenta a nova linha
            interGerenciadorDeDadosDAO.escreverArquivoCsv(interGerenciadorDeDadosDAO.montarLinhaProduto(entradaDeMercadoria), caminho);
        } else {
            try {
                // Cria arquivo temporário para evitar truncamento do CSV em caso de falha na escrita
                Path arquivoTemporario = Files.createTempFile("dadosTemporario", ".csv");
                interGerenciadorDeDadosDAO.escreverArquivoCsv("Data de Validade;Código De Barra;Nome do Produto;Preço De Venda;Quantidade Pacotes Entrada;Preço Da Compra;Categoria", arquivoTemporario);

                List<String> listaEstoque = listaNova.stream()
                        .map(linha -> interGerenciadorDeDadosDAO.montarLinhaProduto(linha))
                        .toList();

                listaEstoque.forEach(linha -> interGerenciadorDeDadosDAO.escreverArquivoCsv(linha, arquivoTemporario));

                interGerenciadorDeDadosDAO.atualizacaoDeEstoque(caminho, arquivoTemporario);

                arquivoTemporario.toFile().deleteOnExit();

            } catch (IOException e) {
                throw new RuntimeException("erro ao cadastra.", e);
            }

        }
    }

    // Acrescenta linhas de produtos pré-cadastrados ao CSV de estoque da loja
    public void adicionarProdutoExistente(String nomeDaPasta, List<String> listaPronta) {

        if (!listaPronta.isEmpty()) {
            Path caminho = CaminhosDados.caminho.resolve(nomeDaPasta).resolve(CaminhosDados.arquivoProdutoCsv);
            listaPronta.forEach(linha -> interGerenciadorDeDadosDAO.escreverArquivoCsv(linha, caminho));
        }

    }

    // Lê as linhas brutas do CSV de produtos no caminho informado
    public List<String> exibirProduto(Path caminho) {

        List<String> listaProduto = interGerenciadorDeDadosDAO.leitorDeArquivo(caminho);

        return listaProduto;
    }


}
