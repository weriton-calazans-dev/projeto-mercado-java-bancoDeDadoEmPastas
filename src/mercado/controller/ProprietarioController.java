package mercado.controller;

import mercado.fabrica.FabricaObj;
import mercado.interfaces.InterGerenciadorDeDadosDAO;
import mercado.interfaces.proprietario.InterProprietarioDAO;
import mercado.interfaces.proprietario.InterProprietarioController;
import mercado.model.entities.Proprietario;
import mercado.util.CaminhosDados;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Stream;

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
   public void cadastraProprietario(String nome,String cpf,String senha,String enderecoDaLoja,String nomeDaLoja){
       try {

           // Envia a entidade para ser salva na camada de dados
           interProprietarioDAO.cadastraProprietario( FabricaObj.proprietarioObj(nome ,cpf ,senha ,enderecoDaLoja ,nomeDaLoja));

       } catch (RuntimeException e) {
           // Relança uma nova RuntimeException mantendo a mensagem original
           throw new RuntimeException(e.getMessage(), e);
       }
   }

    @Override
    public boolean verificacaoDeCadastroExiste(Proprietario proprietario) {
        Path caminho = CaminhosDados.caminho.resolve(CaminhosDados.arquivoCadastroProprietariosCsv);
        if(interGerenciadorDeDadosDAO.verificadorCaminhoExiste(caminho)){
            try (Stream<String> linhas = Files.lines(caminho, StandardCharsets.UTF_8)){
                return
                        linhas.skip(1)
                                .filter(linha -> !linha.isBlank())
                                .map(linha -> linha.split(";"))
                                .filter(linha -> linha.length > 0)
                                .map(linha -> FabricaObj.proprietarioObj(linha[0],linha[1],linha[2],linha[3],linha[4]))
                                .anyMatch(p -> p.equals(proprietario));


            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

          return false;
    }

    // Método reservado para o fluxo de acesso ao mercado (ainda não implementado)
    @Override
   public void acessarMercado(){

   }
}
