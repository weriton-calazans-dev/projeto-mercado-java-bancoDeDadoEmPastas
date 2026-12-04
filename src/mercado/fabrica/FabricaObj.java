package mercado.fabrica;

import mercado.controller.ProprietarioController;
import mercado.dao.GerenciadorDeDadosDAO;
import mercado.dao.ProprietarioDAO;
import mercado.view.MenuProprietario;
import mercado.view.PrimeiroMenu;

public class FabricaObj {
    public static PrimeiroMenu criarPrimeiroMenu() {
        var gerenciadorDeDados = new GerenciadorDeDadosDAO();
        var proprietarioDAO = new ProprietarioDAO(gerenciadorDeDados);
        var proprietarioController = new ProprietarioController(proprietarioDAO,gerenciadorDeDados);
        var menuProprietario = new MenuProprietario(proprietarioController);

        return new PrimeiroMenu(menuProprietario);
    }
}

