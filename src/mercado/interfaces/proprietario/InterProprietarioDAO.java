package mercado.interfaces.proprietario;

import mercado.model.entities.Proprietario;

// Contrato da camada DAO que define as operações de persistência e acesso relacionadas ao proprietário
public interface InterProprietarioDAO {

    // Em interfaces Java, métodos sem corpo são implicitamente 'public' e 'abstract'.

    // Persiste os dados de um novo proprietário (e sua loja) na camada de dados
    void cadastraProprietario(Proprietario proprietario);

    // Executa ou prepara a consulta/acesso aos dados de um mercado já cadastrado
    void acessarMercado();
}
