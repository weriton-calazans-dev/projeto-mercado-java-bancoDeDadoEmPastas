package mercado.interfaces.produto;

import mercado.model.entities.EntradaDeMercadoria;
import mercado.model.entities.Proprietario;

import java.util.List;
import java.util.Optional;
import java.util.Set;

// Contrato da camada de serviço para regras de negócio de produtos e estoque
public interface InterProdutoServ {

    // Adiciona ou consolida uma entrada de mercadoria no estoque do proprietário
    void adicionarProduto(EntradaDeMercadoria entradaDeMercadoria, Optional<Proprietario> proprietario);

    // Copia produtos de teste não duplicados para a pasta do mercado
    void adicionarProdutoExistente(String nomeDaPasta);

    // Retorna produtos ordenados como EntradaDeMercadoria (numero == 1) ou Produto
    <T> List<?> exibirProduto(String nomeDaPasta, int numero);

    // Identifica itens com validade próxima ou quantidade baixa em estoque
    Set<EntradaDeMercadoria> verificacaoDoEstoque(String nomeDaPasta);
}
