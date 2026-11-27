package mercado.interfaces.proprietario;

import java.nio.file.Path;

// Contrato que define as operações de manipulação de pastas e arquivos CSV na camada de persistência
public interface InterGerenciadorDeDadosDAO {

    // Em interfaces Java, métodos sem corpo são implicitamente 'public' e 'abstract'.

    // Verifica se o diretório ou arquivo representado por 'caminho' já existe no sistema de arquivos
    public Boolean verificadorCaminhoExiste(Path caminho);

    // Verifica se o diretório ou arquivo representado por 'caminho' não existe no sistema de arquivos
    public Boolean verificadorCaminhoNaoExiste(Path caminho);

    // Cria o diretório (ou diretórios necessários) no caminho informado e indica sucesso ou falha
    public Boolean criarPasta(Path caminho);

    // Cria um novo arquivo CSV no caminho especificado e indica sucesso ou falha
    public Boolean criarArquivoCsv(Path caminho);

    // Escreve a linha de cabeçalho inicial no arquivo CSV (recebendo um indicador booleano, o texto e o Path do arquivo)
    public void escritaDaPrimeiraLinha(Boolean caminho, String primeiraLinha,Path caminhoArquivo);

    // Acrescenta ou escreve uma linha de dados no arquivo CSV indicado e retorna se a operação teve sucesso
    public Boolean escreverArquivoCsv(String linhaDaEscrita,Path caminho);
}
