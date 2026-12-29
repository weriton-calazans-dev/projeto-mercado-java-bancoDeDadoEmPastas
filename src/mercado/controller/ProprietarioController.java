package mercado.controller;

import mercado.interfaces.produto.InterProdutoServ;
import mercado.interfaces.proprietario.InterProprietarioController;
import mercado.interfaces.proprietario.InterProprietarioServ;
import mercado.model.entities.EntradaDeMercadoria;
import mercado.model.entities.Proprietario;

import java.util.*;

// Implementa as operações de controle do proprietário, mediando a view e a camada de serviço (Service)
public class ProprietarioController implements InterProprietarioController {

    // Dependências da camada de serviço para regras de negócio de proprietário e produtos
    private InterProprietarioServ interProprietarioServ;
    private InterProdutoServ interProdutoServ;

    // Construtor com injeção de dependência dos serviços
    public ProprietarioController(InterProprietarioServ interProprietarioServ, InterProdutoServ interProdutoServ) {
        this.interProprietarioServ = interProprietarioServ;
        this.interProdutoServ = interProdutoServ;

    }

    // Delega o cadastro de um novo proprietário para a camada de serviço
    @Override
    public void cadastraProprietario(Integer id, String nome, String cpf, String senha, String enderecoDaLoja, String nomeDaLoja) {
        // Envia a entidade para ser salva na camada de dados
        interProprietarioServ.cadastraProprietario(id, nome, cpf, senha, enderecoDaLoja, nomeDaLoja);

    }

    // Verifica se já existe cadastro para o proprietário informado
    @Override
    public boolean verificacaoDeCadastroExiste(Proprietario proprietario) {
        return interProprietarioServ.verificacaoDeCadastroExiste(proprietario);
    }

    // Autentica CPF e senha e retorna o proprietário caso existam correspondentes
    @Override
    public Optional<Proprietario> acessarMercado(String cpf, String senha) {
        return interProprietarioServ.acessarMercado(cpf, senha);

    }

    // Registra uma nova entrada de mercadoria no estoque do proprietário informado
    public void cadastraNovoProduto(EntradaDeMercadoria entradaDeMercadoria, Optional<Proprietario> proprietario) {
        interProdutoServ.adicionarProduto(entradaDeMercadoria, proprietario);
    }

    // Copia produtos pré-cadastrados de teste para a pasta do mercado
    public void adicionarProdutoExistente(String nomeDaPasta) {
        interProdutoServ.adicionarProdutoExistente(nomeDaPasta);
    }

    // Retorna a lista de produtos (EntradaDeMercadoria ou Produto, conforme 'numero')
    public <T> List<?> exibirProduto(String nomeDaPasta, int numero) {
        return interProdutoServ.exibirProduto(nomeDaPasta, numero);
    }

    // Retorna os itens em atenção (validade próxima ou estoque baixo)
    public Set<EntradaDeMercadoria> verificacaoDoEstoque(String nomeDaPasta) {
        return interProdutoServ.verificacaoDoEstoque(nomeDaPasta);
    }
}
