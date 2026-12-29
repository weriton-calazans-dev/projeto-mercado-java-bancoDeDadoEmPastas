package mercado.Main;

import mercado.fabrica.FabricaObj;
import mercado.view.PrimeiroMenu;
import java.util.*;

// Ponto de entrada da aplicação de console do mercado
public class Main {
    public static void main(String[] args) {

        // Garante formatação consistente (como ponto decimal em números e datas)
        Locale.setDefault(Locale.US);

        // Monta o menu inicial com suas dependências configuradas
        PrimeiroMenu primeiroMenu = FabricaObj.criarPrimeiroMenu();

        // Exibe no console o texto inicial do primeiro menu.
        System.out.println(primeiroMenu.primeiroMenu());

        // Captura e processa a opção escolhida pelo usuário no primeiro menu.
        primeiroMenu.opcaoPrimeiroMenu();

    }

}


