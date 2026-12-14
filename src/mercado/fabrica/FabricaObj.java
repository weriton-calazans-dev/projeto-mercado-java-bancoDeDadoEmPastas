package mercado.fabrica;

import mercado.controller.ProprietarioController;
import mercado.dao.GerenciadorDeDadosDAO;
import mercado.dao.ProprietarioDAO;
import mercado.model.entities.Proprietario;
import mercado.view.MenuProprietario;
import mercado.view.PrimeiroMenu;

public class FabricaObj {

    public static Proprietario proprietarioObj(Integer id, String nomeProprietario, String cpf, String senha, String enderecoDaLoja, String nomeDaLoja){
        Proprietario proprietarioObj = new Proprietario(id, nomeProprietario, cpf, senha, enderecoDaLoja, nomeDaLoja);
        return proprietarioObj;
    }
    public static PrimeiroMenu criarPrimeiroMenu() {
        var gerenciadorDeDados = new GerenciadorDeDadosDAO();
        var proprietarioDAO = new ProprietarioDAO(gerenciadorDeDados);
        var proprietarioController = new ProprietarioController(proprietarioDAO,gerenciadorDeDados);
        var menuProprietario = new MenuProprietario(proprietarioController);

        return new PrimeiroMenu(menuProprietario);
    }
}

