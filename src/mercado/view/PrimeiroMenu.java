package mercado.view;

import mercado.interfaces.proprietario.InterMenuProprietario;

// Classe de menu inicial que implementa InterLeituraScanner para herdar métodos padrão de leitura do console
public class PrimeiroMenu implements InterLeituraScanner {

    // Dependência para o menu específico do proprietário (atenção ao nome do campo: "interMeuProprietario")
    private InterMenuProprietario interMeuProprietario;

    // Construtor padrão sem argumentos
    public PrimeiroMenu(){
    }

    // Construtor com injeção da dependência do menu do proprietário
    public PrimeiroMenu(InterMenuProprietario interMeuProprietario){
        this.interMeuProprietario = interMeuProprietario;
    }

    // Retorna o texto formatado do menu inicial usando Text Block (Java 15+)
    public String primeiroMenu(){
        return  """
                   ---------------Bem Vindo----------------
                   -------------Mercado Java---------------
                   1-> Proprietário 
                   2-> Cliente
                   -------Digite o Número Correspondent----
                   ----------------(1 ou 2)----------------\s 
                   """;
    }

    // Lê a escolha do usuário no menu inicial e direciona o fluxo
    public void opcaoPrimeiroMenu(){

        // Lê a opção digitada no console via método default da interface
        String opcaoUsuario = escolhaUsuario();

        // Fluxo da opção 1 (Proprietário)
        if(opcaoUsuario.equals("1")){

            // Exibe/abre o menu do proprietário
            interMeuProprietario.proprietarioMenu();

            // Lê a próxima escolha do usuário após abrir o menu do proprietário
            String opcao = escolhaUsuario();

            // Se escolher "1", inicia o fluxo de cadastro de proprietário
            if(opcao.equals("1")){
               interMeuProprietario.cadastraProprietario();
            }

        }

        // Fluxo da opção 2 (Cliente) - ainda não implementado
        if(opcaoUsuario.equals("2")){

        }

        // Encerra o Scanner ao final da execução do método
        fecharScaner();
    }


}
