package mercado.view;

import mercado.fabrica.FabricaObj;
import mercado.interfaces.proprietario.InterMenuProprietario;
import mercado.interfaces.proprietario.InterProprietarioController;
import mercado.model.entities.EntradaDeMercadoria;
import mercado.model.entities.Proprietario;
import mercado.model.entities.enumeracao.CategoriaDoProduto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.Set;

// Classe de visualização responsável pelo menu e fluxo do proprietário no console
public class MenuProprietario implements InterLeituraScanner, InterMenuProprietario {

    // Dependência da camada de controle (abstração para cadastrar/gerenciar proprietário)
    private InterProprietarioController interProprietarioController;

    // Construtor que recebe e injeta o controller do proprietário
    public MenuProprietario(InterProprietarioController interProprietarioController) {
        this.interProprietarioController = interProprietarioController;
    }

    // Exibe as opções iniciais da área do proprietário no console
    public void proprietarioMenu() {
        System.out.println("-----------------Bem Vindo---------------\n" +
                "-------------Area do Proprietário--------\n" +
                " 1-> Cadastra um novo mercado\n" +
                " 2-> Acessar seu mercado\n" +
                " 3-> Sair\n" +
                "---------Digite o Número Correspondent----\n" +
                "------------------(1 ou 2)----------------\n");
    }

    // Coleta os dados do proprietário e da loja via console e envia ao controller
    @Override
    public void cadastraProprietario() {
        try {
            System.out.println("-----------Cadastro do Proprietário-------------");
            System.out.println();

            // Lê e valida cada campo usando os métodos default herdados de InterLeituraScanner
            Integer id = null;
            String nome = leituraNome();
            String cpf = leituraCpf();
            String senha = senha();
            String enderecoDaLoja = enderecoDaLoja();
            String nomeDaLoja = nomeDaLoja();

            // Impede cadastro duplicado para o mesmo CPF
            if (interProprietarioController.verificacaoDeCadastroExiste(FabricaObj.proprietarioObj(id, nome, cpf, senha, enderecoDaLoja, nomeDaLoja))) {
                System.out.println("Proprietário já cadastrado.");
                return;
            }

            // Delega a geração de ID e persistência ao controller
            interProprietarioController.cadastraProprietario(id, nome, cpf, senha, enderecoDaLoja, nomeDaLoja);

            // Confirma o cadastro apenas se nenhuma exceção for lançada acima
            System.out.println("\nProprietário cadastrado com sucesso.");
            System.out.println();
            acessarMercado();

        } catch (RuntimeException e) {
            // Exibe a mensagem de erro caso ocorra falha/exceção durante o cadastro
            System.out.println(e.getMessage());
        }
    }

    // Autentica o proprietário, exibe alertas de estoque e abre o menu do mercado
    public void acessarMercado() {

        System.out.println("-----------Acessar Mercado-------------");
        System.out.println();

        String cpf = leituraCpf();
        String senha = senha();

        Optional<Proprietario> proprietarioExiste = interProprietarioController.acessarMercado(cpf, senha);

        if (proprietarioExiste.isPresent()) {
            proprietarioExiste
                    .map(Proprietario::getNomeProprietario)
                    .ifPresent(nome -> System.out.println("-----------Bem Vindo Dr. " + nome + "------------"));

            String nomeDaPasta = proprietarioExiste.get().getId() + "_" + proprietarioExiste.get().getNomeProprietario();

            Set<EntradaDeMercadoria> produtoAtencao = interProprietarioController.verificacaoDoEstoque(nomeDaPasta);

            // Exibe alerta caso existam produtos vencendo em breve ou com estoque baixo
            if (!produtoAtencao.isEmpty()) {
                System.out.println();
                System.out.println("Atenção a este produtos do estoque. ");
                System.out.println("Validade próxima do vencimento ou estoque baixo.");
                produtoAtencao.forEach(System.out::println);
                System.out.println();

            }
            menuDeAcesso(proprietarioExiste);

        } else {
            System.out.println("---------Proprietário não existente------------");
        }

    }

    // Exibe e roteia as ações disponíveis dentro do mercado autenticado
    public void menuDeAcesso(Optional<Proprietario> proprietario) {

        System.out.println("""
                ----------Opções do Mercado------------
                1-> Entrada de mercadoria.
                2-> Acessar estoque.
                3-> Quantidade de produto vendido.
                4-> Sair.
                0-> Para colocar produtos cadastrado no seu mercado
                    Para teste.\s
                """);

        String opcao = escolhaUsuario();

        switch (opcao) {
            case "1" -> {
                cadastraNovoProduto(proprietario);
            }
            case "2" -> {
                acessarEstoque(proprietario);
                System.out.println("""
                        ----------Opções do Mercado------------
                        1-> Entrada de mercadoria.
                        2-> Quantidade de produto vendido.
                        3-> Sair.\s
                        """);
                opcao = escolhaUsuario();
                switch (opcao) {
                    case "1" -> cadastraNovoProduto(proprietario);

                    case "2" -> {

                    }

                    case "3" -> System.out.println("Obrigado por usar nosso app. ");

                    default -> System.out.println("Opção não disponível no menu inicial. ");
                }

            }
            case "3" -> {

            }
            case "4" -> System.out.println("Obrigado por usar nosso app. ");

            case "0" -> {

                String nomeDaPasta = proprietario.get().getId() + "_" + proprietario.get().getNomeProprietario();
                interProprietarioController.adicionarProdutoExistente(nomeDaPasta);

                System.out.println("Produtos para teste colocado com sucesso. ");

                System.out.println("""
                        ----------Opções do Mercado------------
                        1-> Cadastra novo produto
                        2-> Acessar estoque
                        3-> Quantidade de produto vendido
                        4-> Sair
                        """);
                opcao = escolhaUsuario();

                switch (opcao) {
                    case "1" -> {
                        cadastraNovoProduto(proprietario);
                    }
                    case "2" -> {
                        acessarEstoque(proprietario);
                    }
                    case "3" -> {

                    }
                    case "4" -> System.out.println("Obrigado por usar nosso app. ");

                    default -> System.out.println("Opção não disponível no menu inicial.");
                }
            }
            default -> System.out.println("Opção não disponível no menu inicial.");
        }
    }

    // Coleta os campos de um novo lote e envia ao controller para cadastro/atualização
    @Override
    public void cadastraNovoProduto(Optional<Proprietario> proprietario) {
        LocalDate dataDeValidade = dataDeValidade();
        Long codigoDeBarra = codigoDeBarra();
        String nomeDoProduto = nomeProduto();
        BigDecimal precoDeVenda = precoVenda();
        Integer quantidadePacotesEntrada = quantidadePacoteEntrada();
        BigDecimal precoDaCompra = precoCompra();
        CategoriaDoProduto categoriaDoProduto = CategoriaDoProduto.valueOf(categoriaProduto());

        interProprietarioController.cadastraNovoProduto(FabricaObj.entradaDeMercadoria(
                FabricaObj.produto(dataDeValidade, codigoDeBarra, nomeDoProduto, precoDeVenda, categoriaDoProduto),
                quantidadePacotesEntrada, precoDaCompra), proprietario);

        System.out.println("Produto cadastrado com sucesso. ");

    }

    // Consulta e imprime os itens atuais do estoque da loja
    @Override
    public void acessarEstoque(Optional<Proprietario> proprietario) {
        String nomeDaPasta = proprietario.get().getId() + "_" + proprietario.get().getNomeProprietario();

        List list = interProprietarioController.exibirProduto(nomeDaPasta, 1);
        System.out.println("-------------------------------Produtos do Estoque------------------------------");
        System.out.println();
        System.out.println(" Nome do produto / Data de Validade / Código de Barra / Valor de Venda / Categoria / Quantedade no Estoque / Preço de Compra / ");
        System.out.println();
        list.forEach(System.out::println);


    }

    @Override
    public void quantidadeDeProdutoVendido() {

    }
}
