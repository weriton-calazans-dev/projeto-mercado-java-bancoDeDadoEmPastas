package mercado.interfaces.proprietario;

import mercado.model.entities.Proprietario;

import java.util.Optional;

// Contrato da camada DAO que define as operações de persistência e acesso relacionadas ao proprietário
public interface InterProprietarioDAO {

    // Em interfaces Java, métodos sem corpo são implicitamente 'public' e 'abstract'.

    // Persiste os dados de um novo proprietário (e sua loja) na camada de dados
    void executarProprietario(Proprietario proprietario);

    void cadastraProprietario(Integer id, String nome,String cpf,String senha,String enderecoDaLoja,String nomeDaLoja);

    boolean verificacaoDeCadastroExiste(Proprietario proprietario);

    // Executa ou prepara a consulta/acesso aos dados de um mercado já cadastrado
    Optional<Proprietario> acessarMercado(String cpf, String senha);

    void adicionarProduto(String linhaProdutoCsv,Optional<Proprietario> proprietario);

    void adicionarProdutoExistente(String nomeDaPasta);
}
