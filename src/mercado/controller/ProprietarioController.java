package mercado.controller;

import mercado.interfaces.InterProdutoServ;
import mercado.interfaces.proprietario.InterProprietarioDAO;
import mercado.interfaces.proprietario.InterProprietarioController;
import mercado.model.entities.EntradaDeMercadoria;
import mercado.model.entities.Proprietario;

import java.util.*;

// Implementa as operações de controle do proprietário, mediando a view e a camada de persistência (DAO)
public class ProprietarioController implements InterProprietarioController {

    // Dependência da abstração do DAO para persistir ou consultar dados de proprietário
   private InterProprietarioDAO interProprietarioDAO;
   private InterProdutoServ interProdutoServ;

    // Construtor com injeção de dependência do DAO
   public ProprietarioController(InterProprietarioDAO interProprietarioDAO,InterProdutoServ interProdutoServ){
       this.interProprietarioDAO = interProprietarioDAO;
       this.interProdutoServ = interProdutoServ;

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
       interProdutoServ.adicionarProduto(entradaDeMercadoria,proprietario);
   }

    public void adicionarProdutoExistente(String nomeDaPasta){
        interProdutoServ.adicionarProdutoExistente(nomeDaPasta);
    }
    public <T> List<?> exibirProduto(String nomeDaPasta, int numero){
       return interProdutoServ.exibirProduto(nomeDaPasta,numero);
    }

    public Set<EntradaDeMercadoria> verificacaoDoEstoque(String nomeDaPasta){
       return interProdutoServ.verificacaoDoEstoque(nomeDaPasta);
    }
}
