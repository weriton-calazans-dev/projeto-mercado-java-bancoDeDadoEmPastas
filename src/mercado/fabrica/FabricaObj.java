package mercado.fabrica;

import mercado.controller.ProprietarioController;
import mercado.dao.GerenciadorDeDadosDAO;
import mercado.dao.ProdutoDAO;
import mercado.dao.ProprietarioDAO;
import mercado.model.entities.EntradaDeMercadoria;
import mercado.model.entities.Produto;
import mercado.model.entities.Proprietario;
import mercado.model.entities.enumeracao.CategoriaDoProduto;
import mercado.service.ProdutoServ;
import mercado.service.ProprietarioServ;
import mercado.view.MenuProprietario;
import mercado.view.PrimeiroMenu;

import java.math.BigDecimal;
import java.time.LocalDate;

// Fábrica estática responsável por instanciar entidades e montar o grafo de dependências da aplicação
public class FabricaObj {

    // Cria uma instância de Proprietario
    public static Proprietario proprietarioObj(Integer id, String nomeProprietario, String cpf, String senha, String enderecoDaLoja, String nomeDaLoja){
        Proprietario proprietarioObj = new Proprietario(id, nomeProprietario, cpf, senha, enderecoDaLoja, nomeDaLoja);
        return proprietarioObj;
    }

    // Cria uma instância de Produto
    public static Produto produto(LocalDate dataValidade, Long codigoDeBarra, String nomeProduto, BigDecimal precoDeVenda, CategoriaDoProduto categoriaDoProduto){
        return new Produto(dataValidade,codigoDeBarra,nomeProduto,precoDeVenda,categoriaDoProduto);
    }

    // Cria uma instância de EntradaDeMercadoria
    public static EntradaDeMercadoria entradaDeMercadoria(Produto produto, Integer quantidadePacotesEntrada,BigDecimal precoDaCompra){
        return new EntradaDeMercadoria(produto,quantidadePacotesEntrada,precoDaCompra);
    }

    // Instancia e conecta DAOs, Services, Controller e Views para iniciar a aplicação
    public static PrimeiroMenu criarPrimeiroMenu() {
        GerenciadorDeDadosDAO gerenciadorDeDados = new GerenciadorDeDadosDAO();
        ProprietarioDAO proprietarioDAO = new ProprietarioDAO(gerenciadorDeDados);
        ProdutoDAO produtoDAO = new ProdutoDAO(gerenciadorDeDados);
        ProdutoServ produtoServ = new ProdutoServ(gerenciadorDeDados, produtoDAO);
        ProprietarioServ proprietarioServ = new ProprietarioServ(gerenciadorDeDados,proprietarioDAO);
        ProprietarioController proprietarioController = new ProprietarioController(proprietarioServ,produtoServ);
        MenuProprietario menuProprietario = new MenuProprietario(proprietarioController);

        return new PrimeiroMenu(menuProprietario);
    }
}

