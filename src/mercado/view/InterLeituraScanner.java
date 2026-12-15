package mercado.view;

import mercado.util.FormataData;
import mercado.util.ValidacaoUtil;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Scanner;

// Interface que centraliza métodos padrão de leitura de dados do console via Scanner
public interface InterLeituraScanner {

    // Em interfaces, atributos são implicitamente public, static e final.
    // Compartilha uma única instância de Scanner lendo da entrada padrão (System.in).
    Scanner input = new Scanner(System.in);

    // O modificador 'default' permite que o método da interface tenha implementação padrão,
    // podendo ser usado diretamente pelas classes que implementam a interface ou sobrescrito.

    // Solicita e valida a entrada repetidamente até que ValidacaoUtil.validarEntradaUsuario retorne true
    default String escolhaUsuario(){
       String escolhaUsuario;
       Boolean validar;
       do{
        escolhaUsuario = input.nextLine();
        validar = ValidacaoUtil.validarEntradaUsuario(escolhaUsuario);
        if (!validar){
            System.out.println("Opção inválida! Digite apenas um número.");
        }
       } while (validar == false);

        return escolhaUsuario;
    }

    // Solicita e valida o CPF repetidamente até que ValidacaoUtil.validarCpf retorne true
    default String leituraCpf (){
        String numeroCpf;
        Boolean validar;
        do{
            System.out.println("Digite o seu Cpf ( Ex: 123456789-00 ) ");
            numeroCpf = input.nextLine();
            validar = ValidacaoUtil.validarCpf(numeroCpf);
            if(!validar){
                System.out.println("CPF inválido! Verifique o formato e os dígitos.");
            }
        } while (validar == false);

        return numeroCpf;
    }

    // Solicita e valida o nome repetidamente aceitando apenas letras conforme ValidacaoUtil
    default String leituraNome () {
        String nomePessoa;
        Boolean validar;
        do {
            System.out.println("Digite seu Nome: ");
            nomePessoa = input.nextLine();
            validar = ValidacaoUtil.validarNome(nomePessoa);
            if(!validar){
                System.out.println("Nome inválido! Digite apenas letras e espaços.");
            }

        } while (validar == false);

        return nomePessoa;
    }

    // Lê e retorna o número de celular digitado no console
    default String numeroCelular(){
        System.out.println("Digite o número do celular: ");
        String numeroCelular = input.nextLine();
        return numeroCelular;
    }

    // Lê e retorna o nome do produto
    default String nomeProduto(){
        System.out.println("Digite o nome do produto: ");
        String produto = input.nextLine();
        return produto;
    }

    // Lê um código de barras inteiro e consome a quebra de linha pendente com nextLine()
    default Integer codigoDeBarra(){
        System.out.println("Digite o número do código de barra: ");
        Integer codigoDeBarra = input.nextInt();
        input.nextLine();
        return codigoDeBarra;
    }

    // Lê e retorna o preço de venda como BigDecimal (evita imprecisão de ponto flutuante em valores monetários)
    default BigDecimal precoDeVenda(){
        System.out.println("Digite o preço de venda: ");
        BigDecimal precoDeVenda = new BigDecimal(input.nextLine());
        return precoDeVenda;
    }

    // Lê e retorna a quantidade de pacotes na entrada de estoque
    default Integer quantidadePacoteEntrada(){
        System.out.println("Digite a quantidade de pacote de entrada: ");
        Integer quantidadePacoteEntrada = input.nextInt();
        return quantidadePacoteEntrada;
    }

    // Lê e retorna o preço de compra por pacote como BigDecimal
    default BigDecimal precoDaCompra(){
        System.out.println("Digite o valor da compro do produto por pacote: ");
        BigDecimal precoDaCompra = input.nextBigDecimal();
        input.nextLine();
        return precoDaCompra;
    }

    // Solicita e valida a senha repetidamente (mínimo de 6 dígitos segundo regra/mensagem)
    default String senha(){
        String senha;
        Boolean validar;
        do {
            System.out.println("Digite sua senha de no mínimo 6 digito: ");
            senha = input.nextLine();
            validar = ValidacaoUtil.validarSenha(senha);
            if (!validar){
                System.out.println("Senha inválida! Digite ao menos 6 caracteres alfanuméricos.");
            }
        } while (validar == false);

        return senha;
    }

    // Solicita e valida o endereço da loja seguindo o formato esperado por ValidacaoUtil
    default String enderecoDaLoja(){
        String enderecoDaLoja;
        Boolean validar;
        do {
            System.out.println("Digite o endereço da loja:");
            System.out.println("Ex.: rua: Av. Agamenon Magalhães, número: 1000, bairro: Bela Vista, cidade: Recife");
            enderecoDaLoja = input.nextLine();
            validar = ValidacaoUtil.validarEnderecoDaLoja(enderecoDaLoja);
            if (!validar){
                System.out.println("Endereço inválido! Digite conforme o exemplo acima.");
            }
        } while (validar == false);

        return enderecoDaLoja;
    }

    // Solicita e valida o nome da loja usando a mesma validação de nome
    default String nomeDaLoja(){
        String nomeDaLoja;
        Boolean validar;
        do {
            System.out.println("Digite o nome da loja: ");
            nomeDaLoja = input.nextLine();
            validar = ValidacaoUtil.validarNome(nomeDaLoja);
            if(!validar){
                System.out.println("Nome da loja inválido! Digite apenas letras e espaços.");
            }

        } while (validar == false);

        return nomeDaLoja;
    }

    // Lê uma quantidade de pacotes inteira e limpa o buffer da quebra de linha com nextLine()
    default Integer quantidadeDePacote(){
        System.out.println("Digite a quantidade de pacote: ");
        Integer quantidadeDePacote = input.nextInt();
        input.nextLine();
        return quantidadeDePacote;
    }

    default LocalDate dataDeValidade(){
        System.out.println("Digite a data de validade do produto: dd/MM/yyyy ");
        String dataValidadeStrin = input.nextLine();
        try {
            LocalDate dataDeValidade = LocalDate.parse(dataValidadeStrin,FormataData.formatarData);
            return dataDeValidade;
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }

    }
    default String categoriaProduto(){
        System.out.println("""
                              Digite a categoria do produto
                              Ex:
                              ALIMENTOS
                              LIMPESA
                              BEBIDAS
                              HORTIFRUTI\s  
                              """);
        return input.nextLine().toUpperCase();
    }
    // Fecha o Scanner (atenção: fechar Scanner em System.in também encerra System.in na JVM)
    default void fecharScaner (){
        input.close();
    }
}
