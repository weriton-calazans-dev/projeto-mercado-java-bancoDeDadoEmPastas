package mercado.controller;

import mercado.interfaces.produto.InterProdutoDao;
import mercado.interfaces.proprietario.InterProprietarioDAO;
import mercado.interfaces.proprietario.InterProprietarioController;
import mercado.model.entities.EntradaDeMercadoria;
import mercado.model.entities.Proprietario;

import java.util.*;

// Implementa as operações de controle do proprietário, mediando a view e a camada de persistência (DAO)
public class ProprietarioController implements InterProprietarioController {

    // Dependência da abstração do DAO para persistir ou consultar dados de proprietário
   private InterProprietarioDAO interProprietarioDAO;
   private InterProdutoDao interProdutoDao;

    // Construtor com injeção de dependência do DAO
   public ProprietarioController(InterProprietarioDAO interProprietarioDAO,InterProdutoDao interProdutoDao){
       this.interProprietarioDAO = interProprietarioDAO;
       this.interProdutoDao = interProdutoDao;

   }

    // Instancia a entidade Proprietario e delega a persistência ao DAO
    @Override
   public void cadastraProprietario(Integer id, String nome,String cpf,String senha,String enderecoDaLoja,String nomeDaLoja) {
       // Envia a entidade para ser salva na camada de dados
       interProprietarioDAO.cadastraProprietario(id,nome,cpf,senha,enderecoDaLoja,nomeDaLoja);

    }

    @Override
    public boolean verificacaoDeCadastroExiste(Proprietario proprietario) {
       return interProprietarioDAO.verificacaoDeCadastroExiste(proprietario);
    }

    @Override
   public Optional<Proprietario> acessarMercado(String cpf, String senha){
      return interProprietarioDAO.acessarMercado(cpf,senha);

   }
   public void cadastraNovoProduto(EntradaDeMercadoria entradaDeMercadoria,Optional<Proprietario> proprietario){
        interProdutoDao.cadastraProduto(entradaDeMercadoria,proprietario);
   }

    public void adicionarProdutoExistente(String nomeDaPasta){
        interProdutoDao.adicionarProdutoExistente(nomeDaPasta);
    }
}
