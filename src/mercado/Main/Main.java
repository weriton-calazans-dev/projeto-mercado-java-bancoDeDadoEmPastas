package mercado.Main;

import mercado.controller.ProprietarioController;
import mercado.dao.repository.GerenciadorDeDadosDAO;
import mercado.dao.repository.ProprietarioDAO;
import mercado.view.MenuProprietario;
import mercado.view.PrimeiroMenu;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {

        // garantindo formatação consistente (como ponto decimal em números e datas).
        Locale.setDefault(Locale.US);

        // Instancia e conecta as camadas da aplicação (injeção de dependência manual):
        // GerenciadorDeDadosDAO -> ProprietarioDAO -> ProprietarioController -> MenuProprietario -> PrimeiroMenu
        PrimeiroMenu primeiroMenu = new PrimeiroMenu(
                new MenuProprietario(
                        new ProprietarioController(
                                new ProprietarioDAO(
                                        new GerenciadorDeDadosDAO()
                                )
                        )
                )
        );

        // Exibe no console o texto inicial do primeiro menu.
        System.out.println(primeiroMenu.primeiroMenu());

        // Captura e processa a opção escolhida pelo usuário no primeiro menu.
        primeiroMenu.opcaoPrimeiroMenu();

    }
}


