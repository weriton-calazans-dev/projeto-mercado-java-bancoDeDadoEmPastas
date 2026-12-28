package mercado.interfaces.produto;

import mercado.model.entities.EntradaDeMercadoria;

import java.nio.file.Path;
import java.util.List;

public interface InterProdutoDao {

    void cadastraProduto(Path caminho, List<EntradaDeMercadoria> listaNova, EntradaDeMercadoria entradaDeMercadoria);

    void adicionarProdutoExistente(String nomeDaPasta);

    List<String> exibirProduto(Path caminho);
}
