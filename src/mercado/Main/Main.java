package mercado.Main;


import mercado.fabrica.FabricaDao;
import mercado.view.PrimeiroMenu;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {

        // garantindo formatação consistente (como ponto decimal em números e datas).
        Locale.setDefault(Locale.US);

        PrimeiroMenu primeiroMenu = FabricaDao.criarPrimeiroMenu();
        // Exibe no console o texto inicial do primeiro menu.
        System.out.println(primeiroMenu.primeiroMenu());

        // Captura e processa a opção escolhida pelo usuário no primeiro menu.
        primeiroMenu.opcaoPrimeiroMenu();

    }
}


