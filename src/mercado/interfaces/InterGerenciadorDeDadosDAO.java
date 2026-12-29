package mercado.interfaces;

import mercado.model.entities.EntradaDeMercadoria;

import java.nio.file.Path;
import java.util.List;

// Contrato que define as operações de manipulação de pastas e arquivos CSV na camada de persistência
public interface InterGerenciadorDeDadosDAO {

    // Em interfaces Java, métodos sem corpo são implicitamente 'public' e 'abstract'.

    // Verifica se o diretório ou arquivo representado por 'caminho' já existe no sistema de arquivos
    Boolean verificadorCaminhoExiste(Path caminho);

    // Verifica se o diretório ou arquivo representado por 'caminho' não existe no sistema de arquivos
    Boolean verificadorCaminhoNaoExiste(Path caminho);

    // Cria o diretório (ou diretórios necessários) no caminho informado e indica sucesso ou falha
    Boolean criarPasta(Path caminho);

    // Cria um novo arquivo CSV no caminho especificado e indica sucesso ou falha
    Boolean criarArquivoCsv(Path caminho);

    // Escreve a linha de cabeçalho inicial no arquivo CSV (recebendo um indicador booleano, o texto e o Path do arquivo)
    Boolean escritaDaPrimeiraLinha(Boolean caminho, String primeiraLinha, Path caminhoArquivo);

    // Acrescenta ou escreve uma linha de dados no arquivo CSV indicado e retorna se a operação teve sucesso
    Boolean escreverArquivoCsv(String linhaDaEscrita, Path caminho);

    // Converte um objeto EntradaDeMercadoria em uma linha formatada para CSV
    String montarLinhaProduto(EntradaDeMercadoria produto);

    // Lê as linhas de um arquivo no caminho informado
    List<String> leitorDeArquivo(Path caminho);

    // Substitui o arquivo de estoque atual (caminho1) pelo arquivo atualizado (caminho2)
    Boolean atualizacaoDeEstoque(Path caminho1, Path caminho2);

    // deletar produtos

}
