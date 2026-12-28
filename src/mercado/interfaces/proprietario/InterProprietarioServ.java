package mercado.interfaces.proprietario;

import mercado.model.entities.Proprietario;

import java.util.Optional;

public interface InterProprietarioServ {
    void cadastraProprietario(Integer id, String nome,String cpf,String senha,String enderecoDaLoja,String nomeDaLoja);
    boolean verificacaoDeCadastroExiste(Proprietario proprietario);
    Optional<Proprietario> acessarMercado(String cpf, String senha);
}
