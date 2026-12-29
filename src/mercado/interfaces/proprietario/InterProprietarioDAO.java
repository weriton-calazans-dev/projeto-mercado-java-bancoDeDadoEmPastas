package mercado.interfaces.proprietario;

import mercado.model.entities.Proprietario;

import java.nio.file.Path;
import java.util.List;

// Contrato da camada DAO que define as operações de persistência e acesso relacionadas ao proprietário
public interface InterProprietarioDAO {

    // Cria a estrutura inicial do proprietário e grava seu registro no CSV
    void executarProprietario(Proprietario proprietario);

    // Lê e retorna todos os proprietários cadastrados no CSV
    List<Proprietario> listaProprietario(Path caminho);
}
