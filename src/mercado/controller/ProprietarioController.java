package mercado.controller;

import mercado.interfaces.proprietario.InterProprietarioDAO;
import mercado.interfaces.proprietario.InterProprietarioController;
import mercado.model.entities.Proprietario;
import mercado.util.CaminhosDados;

import java.nio.file.Path;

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
   public void cadastraProprietario(String cpf,String enderecoDaLoja,String nomeDaLoja,String nome,String senha){
       try {
           // Cria a entidade de domínio com os dados recebidos da view
           Proprietario proprietario = new Proprietario(cpf,enderecoDaLoja,nomeDaLoja,nome,senha);

           // Envia a entidade para ser salva na camada de dados
           interProprietarioDAO.cadastraProprietario(proprietario);

       } catch (RuntimeException e) {
           // Relança uma nova RuntimeException mantendo a mensagem original
           throw new RuntimeException(e.getMessage(), e);
       }
   }

    @Override
    public Boolean verificacaoDeCadastroExiste(String cpf, String nomeDaLoja) {


        return null;
    }

    // Método reservado para o fluxo de acesso ao mercado (ainda não implementado)
    @Override
   public void acessarMercado(){

   }
}
