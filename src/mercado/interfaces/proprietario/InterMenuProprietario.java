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

    void acessarMercado();

    void menuDeAcesso(Optional<Proprietario> proprietario);

    void cadastraNovoProduto(Optional<Proprietario> proprietario);

    void acessarEstoque(Optional<Proprietario> proprietario);

    void quantidadeDeProdutoVendido();
}
