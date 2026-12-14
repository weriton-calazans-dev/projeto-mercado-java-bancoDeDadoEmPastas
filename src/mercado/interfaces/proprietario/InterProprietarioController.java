package mercado.interfaces.proprietario;

import mercado.model.entities.Proprietario;

// Contrato que define as operações de controle disponíveis para o fluxo do proprietário
public interface InterProprietarioController {

    // Em interfaces Java, métodos sem corpo são implicitamente 'public' e 'abstract'.
    // Cadastra um novo proprietário e sua loja com os dados informados pela view
    void cadastraProprietario(Integer id, String cpf,String enderecoDaLoja,String nomeDaLoja,String nome,String senha);

    boolean verificacaoDeCadastroExiste(Proprietario proprietario);

    // Inicia ou processa o fluxo de acesso a um mercado já cadastrado
    void acessarMercado();

}
