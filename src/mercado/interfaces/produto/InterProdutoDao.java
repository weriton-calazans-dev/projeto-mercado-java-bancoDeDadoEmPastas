package mercado.interfaces.produto;

import mercado.model.entities.EntradaDeMercadoria;
import mercado.model.entities.Produto;
import mercado.model.entities.Proprietario;

import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public interface InterProdutoDao {
    boolean verificacaoDeCadastroExiste(Proprietario proprietario);

    Optional<Proprietario> acessarMercado(String cpf, String senha);

    void cadastraProduto(Path caminho, String linhaDoProduto);

    void adicionarProdutoExistente(String nomeDaPasta);

    List<String> exibirProduto(Path caminho);
}
