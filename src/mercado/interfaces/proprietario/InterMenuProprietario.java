package mercado.interfaces.proprietario;

import mercado.model.entities.Proprietario;

import java.util.Optional;

// Contrato que define as operações de interface/fluxo disponíveis para o menu do proprietário
public interface InterMenuProprietario {

    // Em interfaces Java, métodos sem corpo são implicitamente 'public' e 'abstract'.

    // Exibe o menu principal de opções do proprietário
    void proprietarioMenu();

    // Inicia o fluxo de cadastro de um novo proprietário
    void cadastraProprietario();

    // Inicia o fluxo de autenticação e acesso ao mercado
    void acessarMercado();

    // Exibe e direciona as opções internas do mercado após o login
    void menuDeAcesso(Optional<Proprietario> proprietario);

    // Coleta dados e cadastra uma nova entrada de mercadoria
    void cadastraNovoProduto(Optional<Proprietario> proprietario);

    // Exibe os produtos armazenados no estoque do proprietário
    void acessarEstoque(Optional<Proprietario> proprietario);

    // Fluxo reservado para consulta de quantidade de produtos vendidos
    void quantidadeDeProdutoVendido();
}
