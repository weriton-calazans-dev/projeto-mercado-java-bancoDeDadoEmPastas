package mercado.dao;

import mercado.interfaces.InterGerenciadorDeDadosDAO;
import mercado.interfaces.produto.InterProdutoDao;
import mercado.model.entities.EntradaDeMercadoria;
import mercado.model.entities.Proprietario;
import mercado.util.CaminhosDados;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class ProdutoDAO implements InterProdutoDao {

    private InterGerenciadorDeDadosDAO interGerenciadorDeDadosDAO;
    
    public ProdutoDAO(InterGerenciadorDeDadosDAO interGerenciadorDeDadosDAO){
        this.interGerenciadorDeDadosDAO = interGerenciadorDeDadosDAO;
    }


    public void cadastraProduto(Path caminho, List<EntradaDeMercadoria> listaNova,EntradaDeMercadoria entradaDeMercadoria){

       if (listaNova.size() <= 0){
          interGerenciadorDeDadosDAO.escreverArquivoCsv(interGerenciadorDeDadosDAO.montarLinhaProduto(entradaDeMercadoria),caminho);
       } else {
            try {

                Path arquivoTemporario = Files.createTempFile("dadosTemporario",".csv");
                interGerenciadorDeDadosDAO.escreverArquivoCsv("Data de Validade;Código De Barra;Nome do Produto;Preço De Venda;Quantidade Pacotes Entrada;Preço Da Compra;Categoria",arquivoTemporario);
                List<String> listaEstoque = listaNova.stream()
                                                    .map(linha -> interGerenciadorDeDadosDAO.montarLinhaProduto(linha))
                                                    .toList();
                listaEstoque.forEach(linha -> interGerenciadorDeDadosDAO.escreverArquivoCsv(linha,arquivoTemporario));

                interGerenciadorDeDadosDAO.atualizacaoDeEstoque(caminho,arquivoTemporario);

                arquivoTemporario.toFile().deleteOnExit();
            } catch (IOException e){
                throw new RuntimeException("erro ao cadastra.",e);
            }

       }
    }

    public void adicionarProdutoExistente(String nomeDaPasta, List<String> listaPronta){

        if (!listaPronta.isEmpty()){
            Path caminho = CaminhosDados.caminho.resolve(nomeDaPasta).resolve(CaminhosDados.arquivoProdutoCsv);
            listaPronta.forEach(linha -> interGerenciadorDeDadosDAO.escreverArquivoCsv(linha, caminho));
        }

    }

    public List <String> exibirProduto(Path caminho){

        List<String> listaProduto = interGerenciadorDeDadosDAO.leitorDeArquivo(caminho);

        return listaProduto;
    }


}
