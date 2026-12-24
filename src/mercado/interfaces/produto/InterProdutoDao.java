package mercado.interfaces.produto;

import mercado.model.entities.EntradaDeMercadoria;
import mercado.model.entities.Proprietario;

import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

public interface InterProdutoDao {
    boolean verificacaoDeCadastroExiste(Proprietario proprietario);

    Optional<Proprietario> acessarMercado(String cpf, String senha);

    void cadastraProduto(Path caminho, List<EntradaDeMercadoria> listaNova, EntradaDeMercadoria entradaDeMercadoria);

    void adicionarProdutoExistente(String nomeDaPasta);

    List<String> exibirProduto(Path caminho);
}
