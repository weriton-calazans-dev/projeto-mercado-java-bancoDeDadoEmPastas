package mercado.controller;

import mercado.interfaces.InterGerenciadorDeDadosDAO;
import mercado.interfaces.proprietario.InterProprietarioDAO;
import mercado.interfaces.proprietario.InterProprietarioController;
import mercado.model.entities.Proprietario;
import mercado.util.CaminhosDados;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

// Implementa as operações de controle do proprietário, mediando a view e a camada de persistência (DAO)
public class ProprietarioController implements InterProprietarioController {

    // Dependência da abstração do DAO para persistir ou consultar dados de proprietário
   private InterProprietarioDAO interProprietarioDAO;
   private InterGerenciadorDeDadosDAO interGerenciadorDeDadosDAO;

    // Construtor padrão sem argumentos
   public ProprietarioController(){
   }

    // Construtor com injeção de dependência do DAO
   public ProprietarioController(InterProprietarioDAO interProprietarioDAO,InterGerenciadorDeDadosDAO interGerenciadorDeDadosDAO){
       this.interProprietarioDAO = interProprietarioDAO;
       this.interGerenciadorDeDadosDAO = interGerenciadorDeDadosDAO;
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
    public boolean verificacaoDeCadastroExiste(String buscar) {
       Path caminho = CaminhosDados.caminho.resolve(CaminhosDados.arquivoCadastroProprietariosCsv);
        boolean temCadastro = false;
        try {
            if (interGerenciadorDeDadosDAO.verificadorCaminhoExiste(caminho)) {
                List<String> linhas = Files.readAllLines(caminho);
                for (int i = 0; i < linhas.size(); i++) {
                        String[] colunas = linhas.get(i).split(";");
                        for (String coluna: colunas){
                           temCadastro = coluna.equals(buscar);
                           if (temCadastro == true){
                               return true;
                           }
                        }
                }

            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return temCadastro;
    }

    // Método reservado para o fluxo de acesso ao mercado (ainda não implementado)
    @Override
   public void acessarMercado(){

   }
}
