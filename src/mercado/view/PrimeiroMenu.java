package mercado.view;

import mercado.fabrica.FabricaObj;
import mercado.interfaces.proprietario.InterMenuProprietario;

// Classe de menu inicial que implementa InterLeituraScanner para herdar métodos padrão de leitura do console
public class PrimeiroMenu implements InterLeituraScanner {

    // Dependência para o menu específico do proprietário (atenção ao nome do campo: "interMenuProprietario")
    private InterMenuProprietario interMenuProprietario;

    // Construtor padrão sem argumentos
    public PrimeiroMenu(){
    }

    // Construtor com injeção da dependência do menu do proprietário
    public PrimeiroMenu(InterMenuProprietario interMenuProprietario){
        this.interMenuProprietario = interMenuProprietario;
    }

    // Retorna o texto formatado do menu inicial usando Text Block (Java 15+)
    public String primeiroMenu(){

        // escrita com a formatação Text Blocks
        return  """
                   ---------------Bem Vindo----------------
                   -------------Mercado Java---------------
                   1-> Proprietário 
                   2-> Cliente
                   3-> Sair
                   -------Digite o Número Correspondent----
                   ----------------(1 ou 2)----------------\s 
                   """;


    }

    // Lê a escolha do usuário no menu inicial e direciona o fluxo
    public void opcaoPrimeiroMenu(){

        // Lê a opção digitada no console via método default da interface
        String opcaoUsuario = escolhaUsuario();

        switch (opcaoUsuario) {
            // Fluxo da opção 1 (Proprietário)
            case "1" -> {
                // Exibe/abre o menu do proprietário
                interMenuProprietario.proprietarioMenu();

                // Lê a próxima escolha do usuário após abrir o menu do proprietário
                String opcao = escolhaUsuario();

                switch (opcao){
                    // Se escolher "1", inicia o fluxo de cadastro de proprietário
                    case "1" -> {
                        interMenuProprietario.cadastraProprietario();
                    }

                    // Se escolher "2", inicia o fluxo de acesso do proprietário
                    case "2" -> {
                        interMenuProprietario.acessarMercado();
                    }

                    case "3" -> System.out.println("Obrigado por usar nosso app. ");

                    default -> System.out.println("Opção não disponível no menu inicial.");
                }
            }

            // Fluxo da opção 2 (Cliente)
            case "2" -> {

            }

            case "3" -> System.out.println("Obrigado por usar nosso app. ");

            default -> System.out.println("Opção não disponível no menu inicial.");


        }


    }


}
