package mercado.dao;

import mercado.interfaces.InterGerenciadorDeDadosDAO;
import mercado.interfaces.produto.InterProdutoDao;
import mercado.model.entities.Proprietario;
import mercado.util.CaminhosDados;

import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

public class ProdutoDAO implements InterProdutoDao {

    private InterGerenciadorDeDadosDAO interGerenciadorDeDadosDAO;
    
    public ProdutoDAO(InterGerenciadorDeDadosDAO interGerenciadorDeDadosDAO){
        this.interGerenciadorDeDadosDAO = interGerenciadorDeDadosDAO;
    }

    @Override
    public boolean verificacaoDeCadastroExiste(Proprietario proprietario) {
        return false;
    }

    @Override
    public Optional<Proprietario> acessarMercado(String cpf, String senha) {
        return Optional.empty();
    }

    public void cadastraProduto(Path caminho, String linhaDoProduto){
        interGerenciadorDeDadosDAO.escreverArquivoCsv(linhaDoProduto,caminho);
    }

    public void adicionarProdutoExistente(String nomeDaPasta){

        List<String> arquivo = interGerenciadorDeDadosDAO.leitorDeArquivo(CaminhosDados.arquivoProdutoProntoCsv);

        arquivo.forEach(linha -> interGerenciadorDeDadosDAO.escreverArquivoCsv(linha,
                CaminhosDados.caminho.resolve(nomeDaPasta).resolve(CaminhosDados.arquivoProdutoCsv)));

    }

    public List <String> exibirProduto(Path caminho){
        List<String> listaProduto = interGerenciadorDeDadosDAO.leitorDeArquivo(caminho);

        return listaProduto;
    }


}
