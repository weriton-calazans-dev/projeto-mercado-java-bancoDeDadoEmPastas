package mercado.interfaces.proprietario;

import mercado.model.entities.Proprietario;

import java.nio.file.Path;
import java.util.List;

// Contrato da camada DAO que define as operações de persistência e acesso relacionadas ao proprietário
public interface InterProprietarioDAO {

    void executarProprietario(Proprietario proprietario);

    List<Proprietario> listaProprietario(Path caminho);
}
