package mercado.service;

import mercado.fabrica.FabricaObj;
import mercado.interfaces.InterGerenciadorDeDadosDAO;
import mercado.interfaces.proprietario.InterProprietarioDAO;
import mercado.interfaces.proprietario.InterProprietarioServ;
import mercado.model.entities.Proprietario;
import mercado.util.CaminhosDados;
import mercado.util.Codificador;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class ProprietarioServ implements InterProprietarioServ {

    private InterGerenciadorDeDadosDAO interGerenciadorDeDadosDAO;
    private InterProprietarioDAO interProprietarioDAO;

    public ProprietarioServ(InterGerenciadorDeDadosDAO interGerenciadorDeDadosDAO,InterProprietarioDAO interProprietarioDAO){
        this.interGerenciadorDeDadosDAO = interGerenciadorDeDadosDAO;
        this.interProprietarioDAO = interProprietarioDAO;
    }

    // Instancia a entidade Proprietario e delega a persistência ao DAO
    @Override
    public void cadastraProprietario(Integer id, String nome,String cpf,String senha,String enderecoDaLoja,String nomeDaLoja){
        try {
            Path caminho = CaminhosDados.caminho.resolve(CaminhosDados.arquivoCadastroProprietariosCsv);

            if(interGerenciadorDeDadosDAO.verificadorCaminhoExiste(caminho)){

                List<Proprietario> listProprietario = interProprietarioDAO.listaProprietario(caminho);

                Integer numeroIdNovo = listProprietario.stream()
                        .reduce((n1,n2) -> n2)
                        .map(Proprietario::getId)
                        .orElse(0) + 1;

                // Envia a entidade para ser salva na camada de dados
               interProprietarioDAO.executarProprietario( FabricaObj.proprietarioObj(numeroIdNovo, nome ,cpf ,senha ,enderecoDaLoja ,nomeDaLoja));

            } else {
                interProprietarioDAO.executarProprietario( FabricaObj.proprietarioObj(1, nome ,cpf ,senha ,enderecoDaLoja ,nomeDaLoja));
            }

        } catch (RuntimeException e) {
            // Relança uma nova RuntimeException mantendo a mensagem original
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    @Override
    public boolean verificacaoDeCadastroExiste(Proprietario proprietario) {

        Path caminho = CaminhosDados.caminho.resolve(CaminhosDados.arquivoCadastroProprietariosCsv);

        if(interGerenciadorDeDadosDAO.verificadorCaminhoExiste(caminho)){

          List<Proprietario> proprietarios = interProprietarioDAO.listaProprietario(caminho);

          return proprietarios.stream()
                  .anyMatch(linha ->linha.getCpf().equals(proprietario.getCpf()));
        }

        return false;
    }

    @Override
    public Optional<Proprietario> acessarMercado(String cpf, String senha) {

        Path caminho = CaminhosDados.caminho.resolve(CaminhosDados.arquivoCadastroProprietariosCsv);

        if(interGerenciadorDeDadosDAO.verificadorCaminhoExiste(caminho)){

                List<Proprietario> propeietario =interProprietarioDAO.listaProprietario(caminho);

                return propeietario.stream()
                        .filter(linha -> linha.getCpf().equals(cpf))
                        .filter(linha -> Codificador.verificaSenha(senha,linha.getSenha()))
                        .findFirst();

        }

        return Optional.empty();
    }
}
