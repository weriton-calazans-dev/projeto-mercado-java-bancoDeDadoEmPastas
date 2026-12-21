package mercado.interfaces;

import mercado.model.entities.EntradaDeMercadoria;
import mercado.model.entities.Proprietario;

import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public interface InterProdutoServ {

    void adicionarProduto(EntradaDeMercadoria entradaDeMercadoria,Optional<Proprietario> proprietario);

    void adicionarProdutoExistente(String nomeDaPasta);

    <T> List<?> exibirProduto(String nomeDaPasta, int numero);
}
