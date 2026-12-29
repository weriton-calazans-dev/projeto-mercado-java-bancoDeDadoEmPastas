package mercado.interfaces.produto;

import mercado.model.entities.EntradaDeMercadoria;
import mercado.model.entities.Proprietario;

import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface InterProdutoServ {

    void adicionarProduto(EntradaDeMercadoria entradaDeMercadoria,Optional<Proprietario> proprietario);

    void adicionarProdutoExistente(String nomeDaPasta);

    <T> List<?> exibirProduto(String nomeDaPasta, int numero);

    Set<EntradaDeMercadoria> verificacaoDoEstoque(String nomeDaPasta);
}
