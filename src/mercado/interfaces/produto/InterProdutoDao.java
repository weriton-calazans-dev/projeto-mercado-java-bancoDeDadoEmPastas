package mercado.interfaces.produto;

import mercado.model.entities.EntradaDeMercadoria;

import java.nio.file.Path;
import java.util.List;

// Contrato da camada DAO para persistência e consulta de produtos
public interface InterProdutoDao {

    // Cadastra ou atualiza o arquivo CSV de produtos da loja
    void cadastraProduto(Path caminho, List<EntradaDeMercadoria> listaNova, EntradaDeMercadoria entradaDeMercadoria);

    // Adiciona linhas de produtos pré-existentes na pasta do mercado informado
    void adicionarProdutoExistente(String nomeDaPasta, List<String> listaPronta);

    // Lê as linhas do CSV de produtos no caminho informado
    List<String> exibirProduto(Path caminho);
}
