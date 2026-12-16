package mercado.dao;

import mercado.interfaces.InterGerenciadorDeDadosDAO;
import mercado.interfaces.produto.InterProdutoDao;
import mercado.interfaces.proprietario.InterProprietarioDAO;
import mercado.model.entities.EntradaDeMercadoria;
import mercado.model.entities.Proprietario;

import java.util.Optional;

public class ProdutoDAO implements InterProdutoDao{

    private InterGerenciadorDeDadosDAO interGerenciadorDeDadosDAO;
    private InterProprietarioDAO interProprietarioDAO;

    public ProdutoDAO(InterGerenciadorDeDadosDAO interGerenciadorDeDadosDAO,InterProprietarioDAO interProprietarioDAO){
        this.interGerenciadorDeDadosDAO = interGerenciadorDeDadosDAO;
        this.interProprietarioDAO = interProprietarioDAO;
    }
    public void cadastraProduto(EntradaDeMercadoria entradaDeMercadoria, Optional<Proprietario> proprietario){
        interProprietarioDAO.adicionarProduto(interGerenciadorDeDadosDAO.montarLinhaProduto(entradaDeMercadoria),proprietario);

    }

    public void adicionarProdutoExistente(String nomeDaPasta){
        interProprietarioDAO.adicionarProdutoExistente(nomeDaPasta);
    }

}
