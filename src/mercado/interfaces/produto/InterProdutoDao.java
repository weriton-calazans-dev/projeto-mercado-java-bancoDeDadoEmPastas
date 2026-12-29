package mercado.interfaces.produto;

import mercado.model.entities.EntradaDeMercadoria;

import java.nio.file.Path;
import java.util.List;
import java.util.Set;

public interface InterProdutoDao {

    void cadastraProduto(Path caminho, List<EntradaDeMercadoria> listaNova, EntradaDeMercadoria entradaDeMercadoria);

    void adicionarProdutoExistente(String nomeDaPasta, List<String> listaPronta);

    List<String> exibirProduto(Path caminho);
}
