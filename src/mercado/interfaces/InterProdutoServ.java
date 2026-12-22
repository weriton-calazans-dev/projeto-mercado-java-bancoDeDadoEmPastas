package mercado.interfaces;

import mercado.model.entities.EntradaDeMercadoria;
import mercado.model.entities.Proprietario;

import java.util.List;
import java.util.Optional;

public interface InterProdutoServ {

    void adicionarProduto(EntradaDeMercadoria entradaDeMercadoria,Optional<Proprietario> proprietario);

    void adicionarProdutoExistente(String nomeDaPasta);

    <T> List<?> exibirProduto(String nomeDaPasta, int numero);
}
