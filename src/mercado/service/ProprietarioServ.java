package mercado.service;

import mercado.fabrica.FabricaObj;
import mercado.interfaces.InterGerenciadorDeDadosDAO;
import mercado.interfaces.proprietario.InterProprietarioDAO;
import mercado.interfaces.proprietario.InterProprietarioServ;
import mercado.model.entities.Proprietario;
import mercado.util.CaminhosDados;
import mercado.util.Codificador;

import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

// Camada de serviço responsável pelas regras de cadastro, verificação e autenticação de proprietários
public class ProprietarioServ implements InterProprietarioServ {

    private InterGerenciadorDeDadosDAO interGerenciadorDeDadosDAO;
    private InterProprietarioDAO interProprietarioDAO;

    // Injeta dependências de arquivos e persistência de proprietários
    public ProprietarioServ(InterGerenciadorDeDadosDAO interGerenciadorDeDadosDAO, InterProprietarioDAO interProprietarioDAO) {
        this.interGerenciadorDeDadosDAO = interGerenciadorDeDadosDAO;
        this.interProprietarioDAO = interProprietarioDAO;
    }

    // Gera o próximo ID sequencial (ou 1 se o arquivo ainda não existir) e delega o cadastro ao DAO
    @Override
    public void cadastraProprietario(Integer id, String nome, String cpf, String senha, String enderecoDaLoja, String nomeDaLoja) {
        try {
            Path caminho = CaminhosDados.caminho.resolve(CaminhosDados.arquivoCadastroProprietariosCsv);

            if (interGerenciadorDeDadosDAO.verificadorCaminhoExiste(caminho)) {

                List<Proprietario> listProprietario = interProprietarioDAO.listaProprietario(caminho);

                Integer numeroIdNovo = listProprietario.stream()
                        .reduce((n1, n2) -> n2)
                        .map(Proprietario::getId)
                        .orElse(0) + 1;

                // Envia a entidade para ser salva na camada de dados
                interProprietarioDAO.executarProprietario(FabricaObj.proprietarioObj(numeroIdNovo, nome, cpf, senha, enderecoDaLoja, nomeDaLoja));

            } else {
                interProprietarioDAO.executarProprietario(FabricaObj.proprietarioObj(1, nome, cpf, senha, enderecoDaLoja, nomeDaLoja));
            }

        } catch (RuntimeException e) {
            // Relança uma nova RuntimeException mantendo a mensagem original
            throw new RuntimeException(e.getMessage(), e);
        }
    }

    // Verifica se já existe algum proprietário cadastrado com o CPF informado
    @Override
    public boolean verificacaoDeCadastroExiste(Proprietario proprietario) {

        Path caminho = CaminhosDados.caminho.resolve(CaminhosDados.arquivoCadastroProprietariosCsv);

        if (interGerenciadorDeDadosDAO.verificadorCaminhoExiste(caminho)) {

            List<Proprietario> proprietarios = interProprietarioDAO.listaProprietario(caminho);

            return proprietarios.stream()
                    .anyMatch(linha -> linha.getCpf().equals(proprietario.getCpf()));
        }

        return false;
    }

    // Localiza o proprietário pelo CPF e valida a senha em texto puro contra o hash PBKDF2 armazenado
    @Override
    public Optional<Proprietario> acessarMercado(String cpf, String senha) {

        Path caminho = CaminhosDados.caminho.resolve(CaminhosDados.arquivoCadastroProprietariosCsv);

        if (interGerenciadorDeDadosDAO.verificadorCaminhoExiste(caminho)) {

            List<Proprietario> propeietario = interProprietarioDAO.listaProprietario(caminho);

            return propeietario.stream()
                    .filter(linha -> linha.getCpf().equals(cpf))
                    .filter(linha -> Codificador.verificaSenha(senha, linha.getSenha()))
                    .findFirst();

        }

        return Optional.empty();
    }
}
