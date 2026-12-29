package mercado.interfaces.proprietario;

import mercado.model.entities.Proprietario;

import java.util.Optional;

// Contrato da camada de serviço para regras de negócio do proprietário
public interface InterProprietarioServ {

    // Gera o próximo ID e cadastra o proprietário
    void cadastraProprietario(Integer id, String nome,String cpf,String senha,String enderecoDaLoja,String nomeDaLoja);

    // Verifica se já existe cadastro para o CPF informado
    boolean verificacaoDeCadastroExiste(Proprietario proprietario);

    // Valida credenciais e retorna o proprietário autenticado, se existir
    Optional<Proprietario> acessarMercado(String cpf, String senha);
}
