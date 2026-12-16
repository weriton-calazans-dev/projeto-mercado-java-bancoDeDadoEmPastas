package mercado.interfaces.produto;

import mercado.model.entities.EntradaDeMercadoria;
import mercado.model.entities.Proprietario;

import java.util.Optional;

public interface InterProdutoDao {
    void cadastraProduto(EntradaDeMercadoria entradaDeMercadoria, Optional<Proprietario> proprietario);

    void adicionarProdutoExistente(String nomeDaPasta);
}
