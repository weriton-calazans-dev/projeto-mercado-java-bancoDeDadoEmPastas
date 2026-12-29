package mercado.dao;

import mercado.interfaces.InterGerenciadorDeDadosDAO;
import mercado.model.entities.EntradaDeMercadoria;
import mercado.util.FormataData;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.StandardOpenOption;
import java.util.List;
import java.util.stream.Stream;

// Implementa as operações de sistema de arquivos e escrita em CSV usando java.nio.file
public class GerenciadorDeDadosDAO implements InterGerenciadorDeDadosDAO {

    // Verifica se o diretório ou arquivo informado já existe no sistema de arquivos
    @Override
    public Boolean verificadorCaminhoExiste(Path caminho) {
        return Files.exists(caminho);
    }

    // Verifica se o diretório ou arquivo informado não existe no sistema de arquivos
    @Override
    public Boolean verificadorCaminhoNaoExiste(Path caminho) {
        return Files.notExists(caminho);
    }

    // Cria o diretório e eventuais pastas pai inexistentes; retorna true se bem-sucedido
    @Override
    public Boolean criarPasta(Path caminho) {
        try {
            Files.createDirectories(caminho);
            return true;
        } catch (IOException e) {
            throw new RuntimeException("Erro ao criar pastas. ");
        }
    }

    // Cria um novo arquivo CSV vazio no caminho indicado; retorna true se bem-sucedido
    @Override
    public Boolean criarArquivoCsv(Path caminho) {
        try {
            Files.createFile(caminho);
            return true;
        } catch (IOException e) {
            throw new RuntimeException("Erro ao criar arquivo.csv. ");
        }
    }

    // Escreve a linha inicial (ex.: cabeçalho) em UTF-8 quando a condição 'caminho' for verdadeira
    @Override
    public Boolean escritaDaPrimeiraLinha(Boolean caminho, String primeiraLinha, Path caminhoArquivo) {
        if (caminho) {
            try {
                // APPEND adiciona ao final; CREATE cria o arquivo caso ele ainda não exista
                Files.writeString(
                        caminhoArquivo
                        ,primeiraLinha + System.lineSeparator(),
                        StandardCharsets.UTF_8,
                        StandardOpenOption.APPEND,
                        StandardOpenOption.CREATE);
                return true;
            } catch (IOException e) {
                throw new RuntimeException("Erro ao escrever a primeira linha do arquivo. ");
            }
        }
        return false;
    }

    // Acrescenta uma linha de texto em UTF-8 no arquivo CSV informado; retorna true se bem-sucedido
    @Override
    public Boolean escreverArquivoCsv(String linhaDaEscrita, Path caminho) {
        try {
            Files.writeString(
                    caminho
                    ,linhaDaEscrita + System.lineSeparator(),
                    StandardCharsets.UTF_8,
                    StandardOpenOption.APPEND,//Adiciona o texto ao final.
                    StandardOpenOption.CREATE);//Cria o arquivo se não existir.
            return true;
        } catch (IOException e) {
            throw new RuntimeException("Erro ao escrever arquivo. ");
        }
    }

    // Substitui o arquivo de destino (caminho1) pelo arquivo atualizado (caminho2) de forma atômica no sistema de arquivos
    @Override
    public Boolean atualizacaoDeEstoque(Path caminho1, Path caminho2) {

        try {
            Files.move(
                    caminho2
                    , caminho1
                    , StandardCopyOption.REPLACE_EXISTING);
            return true;
        } catch (IOException e) {
            throw new RuntimeException("Erro ao escrever arquivo. ");
        }

    }


    // Serializa um objeto EntradaDeMercadoria em uma linha CSV delimitada por ponto e vírgula
    public String montarLinhaProduto(EntradaDeMercadoria produto) {
        return String.join(";",
                produto.getProduto().getDataValidade().format(FormataData.formatarData),
                String.valueOf(produto.getProduto().getCodigoDeBarra()),
                produto.getProduto().getNomeProduto(),
                String.valueOf(produto.getProduto().getPrecoDeVenda()),
                String.valueOf(produto.getQuantidadePacotesEntrada()),
                String.valueOf(produto.getPrecoDaCompra()),
                String.valueOf(produto.getProduto().getCategoriaDoProduto()));
    }

    // Lê todas as linhas de um arquivo em UTF-8 e retorna como lista imutável
    public List<String> leitorDeArquivo(Path caminho) {
        try (Stream<String> linhas = Files.lines(caminho, StandardCharsets.UTF_8)) {
            return linhas.toList();
        } catch (Exception e) {
            throw new RuntimeException("Erro ao ler arquivo. ", e);
        }
    }

    // deletar produtos

}
