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
        String nome;
        Boolean validar ;

        do {
            System.out.println("Digite o nome do produto: ");
            nome = input.nextLine();
            validar = !nome.isBlank();
            if (!validar){
                System.out.println("Nome invalido. ");
            }
        } while (validar == false);

        return nome;
    }

    // Lê um código de barras inteiro e consome a quebra de linha pendente com nextLine()
    default Long codigoDeBarra(){
        String  codigoDeBarra;
        Boolean validador ;

        do{
            System.out.println("Digite o número do código de barra: ");
            codigoDeBarra = input.nextLine();
            validador =ValidacaoUtil.validarApenasNumero(codigoDeBarra);

            if (!validador){
                System.out.println("Código de barra invalido. ");
            }

        }while (validador == false);

        return Long.valueOf(codigoDeBarra);

    }

    // Lê e retorna o preço de venda como BigDecimal (evita imprecisão de ponto flutuante em valores monetários)
    default BigDecimal precoVenda(){
        String preco;
        Boolean validar;
        do{
            System.out.println("Digite o preço de venda: ");
            preco = input.nextLine();
            validar = ValidacaoUtil.validarPreco(preco);
            if (!validar){
                System.out.println("Preço invalido");
            }
        }while (validar == false);

        return new BigDecimal(preco);

    }

    default BigDecimal precoCompra(){
        String preco;
        Boolean validar;
        do{
            System.out.println("Digite o preço da compra: ");
            preco = input.nextLine();
            validar = ValidacaoUtil.validarPreco(preco);
            if (!validar){
                System.out.println("Preço invalido");
            }
        }while (validar == false);

        return new BigDecimal(preco);

    }

    // Lê e retorna a quantidade de pacotes na entrada de estoque
    default Integer quantidadePacoteEntrada(){
        String quantidadeStrin;
        Boolean validar;
        do{
            System.out.println("Digite a quantidade de pacote de entrada: ");
            quantidadeStrin = input.nextLine();
            validar = ValidacaoUtil.validarApenasNumero(quantidadeStrin);
            if (!validar){
                System.out.println("Quantidade de pacotes invalido. ");
            }

        }while (validar == false);

        return Integer.parseInt(quantidadeStrin);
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

        String dataValidadeStrin;
        boolean validar;

        do{
            System.out.println("Digite a data de validade do produto: dd/MM/yyyy ");
            dataValidadeStrin = input.nextLine();
            validar = ValidacaoUtil.validarData(dataValidadeStrin);

            if (!validar){
                System.out.println("Data invalida. Tente novamente");
            }

        } while (validar == false);

        LocalDate dataDeValidade = LocalDate.parse(dataValidadeStrin,FormataData.formatarData);

        return dataDeValidade;
    }

    default String categoriaProduto(){
       String  categoria;
       Boolean validar;

       do{
            System.out.println("""
                                  Digite a categoria do produto
                                  Ex:
                                  ALIMENTOS
                                  LIMPEZA
                                  BEBIDAS
                                  HORTIFRUTI\s  
                                  """);
            categoria = input.nextLine();
            validar = ValidacaoUtil.validarCategoria(categoria);
            if (!validar){
                System.out.println("Categoria invalida. ");
            }
       } while (validar == false);

        return categoria.strip().toUpperCase();
    }
    // Fecha o Scanner (atenção: fechar Scanner em System.in também encerra System.in na JVM)
    default void fecharScaner (){
        input.close();
    }
}
