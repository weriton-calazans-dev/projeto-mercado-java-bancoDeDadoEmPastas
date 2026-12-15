package mercado.controller;

import mercado.interfaces.proprietario.InterProprietarioDAO;
import mercado.interfaces.proprietario.InterProprietarioController;
import mercado.model.entities.Proprietario;

import java.util.*;

// Implementa as operações de controle do proprietário, mediando a view e a camada de persistência (DAO)
public class ProprietarioController implements InterProprietarioController {

    // Dependência da abstração do DAO para persistir ou consultar dados de proprietário
   private InterProprietarioDAO interProprietarioDAO;

    // Construtor padrão sem argumentos
   public ProprietarioController(){
   }

    // Construtor com injeção de dependência do DAO
   public ProprietarioController(InterProprietarioDAO interProprietarioDAO){
       this.interProprietarioDAO = interProprietarioDAO;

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

    // Método reservado para o fluxo de acesso ao mercado (ainda não implementado)
    @Override
   public Optional<Proprietario> acessarMercado(String cpf, String senha){
      return interProprietarioDAO.acessarMercado(cpf,senha);

   }
}
