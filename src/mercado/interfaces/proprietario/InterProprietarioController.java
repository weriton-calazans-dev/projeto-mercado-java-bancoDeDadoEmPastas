package mercado.interfaces.proprietario;

import mercado.model.entities.EntradaDeMercadoria;
import mercado.model.entities.Proprietario;

import java.util.List;
import java.util.Optional;
import java.util.Set;

// Contrato que define as operações de controle disponíveis para o fluxo do proprietário
public interface InterProprietarioController {

    // Em interfaces Java, métodos sem corpo são implicitamente 'public' e 'abstract'.
    // Cadastra um novo proprietário e sua loja com os dados informados pela view
    void cadastraProprietario(Integer id, String nome, String cpf, String senha, String enderecoDaLoja,String nomeDaLoja);

    boolean verificacaoDeCadastroExiste(Proprietario proprietario);

    // Inicia ou processa o fluxo de acesso a um mercado já cadastrado
    Optional<Proprietario> acessarMercado(String cpf, String senha);

    void cadastraNovoProduto(EntradaDeMercadoria entradaDeMercadoria,Optional<Proprietario> proprietario);

    void adicionarProdutoExistente(String nomeDaPasta);

    <T> List<?> exibirProduto(String nomeDaPasta, int numero);

    Set<EntradaDeMercadoria> verificacaoDoEstoque(String nomeDaPasta);
}
