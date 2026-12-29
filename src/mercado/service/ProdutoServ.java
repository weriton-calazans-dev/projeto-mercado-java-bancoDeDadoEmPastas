package mercado.service;

import mercado.fabrica.FabricaObj;
import mercado.interfaces.InterGerenciadorDeDadosDAO;
import mercado.interfaces.produto.InterProdutoServ;
import mercado.interfaces.produto.InterProdutoDao;
import mercado.model.entities.EntradaDeMercadoria;
import mercado.model.entities.Produto;
import mercado.model.entities.Proprietario;
import mercado.model.entities.enumeracao.CategoriaDoProduto;
import mercado.util.CaminhosDados;
import mercado.util.FormataData;

import java.math.BigDecimal;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

// Camada de serviço responsável pelas regras de negócio de produtos e controle de estoque
public class ProdutoServ implements InterProdutoServ {

    InterGerenciadorDeDadosDAO interGerenciadorDeDadosDAO;
    InterProdutoDao interProdutoDao;

    // Injeta dependências de persistência de arquivos e de produtos
    public ProdutoServ(InterGerenciadorDeDadosDAO interGerenciadorDeDadosDAO, InterProdutoDao interProdutoDao) {
        this.interGerenciadorDeDadosDAO = interGerenciadorDeDadosDAO;
        this.interProdutoDao = interProdutoDao;

    }

    // Cópia para o estoque do mercado os produtos de teste que ainda não constam no CSV
    public void adicionarProdutoExistente(String nomeDaPasta) {
        Path caminho = CaminhosDados.arquivoProdutoProntoCsv;

        if (interGerenciadorDeDadosDAO.verificadorCaminhoExiste(caminho)) {
            Path caminhoDoEstoque = CaminhosDados.caminho.resolve(nomeDaPasta).resolve(CaminhosDados.arquivoProdutoCsv);
            if (interGerenciadorDeDadosDAO.verificadorCaminhoExiste(caminhoDoEstoque)) {

                List<String> listaExistente = interProdutoDao.exibirProduto(caminho);
                List<String> listaDoEstoque = interProdutoDao.exibirProduto(caminhoDoEstoque);

                // Ignora cabeçalho, remove linhas vazias e filtra duplicatas exatas
                List<String> listaPronta = listaExistente.stream()
                        .skip(1)
                        .map(String::strip)
                        .filter(linha -> !linha.isBlank())
                        .filter(linha -> !listaDoEstoque.contains(linha))
                        .collect(Collectors.toList());

                interProdutoDao.adicionarProdutoExistente(nomeDaPasta, listaPronta);
            }
        }
    }

    // Adiciona uma nova entrada ao estoque ou soma a quantidade se já existir item equivalente
    public void adicionarProduto(EntradaDeMercadoria entradaDeMercadoria, Optional<Proprietario> proprietario) {

        String idProprietario = String.valueOf(proprietario.get().getId());
        String nomeProprietario = proprietario.get().getNomeProprietario();

        Path caminho = CaminhosDados.caminho.resolve(idProprietario + "_" + nomeProprietario).resolve(CaminhosDados.arquivoProdutoCsv);

        if (interGerenciadorDeDadosDAO.verificadorCaminhoExiste(caminho)) {

            List<String> lista = interProdutoDao.exibirProduto(caminho);
            List<EntradaDeMercadoria> listaMercado = montaListaObjetoEntradaMercadoria(lista);

            // Separa os itens que não correspondem à entrada atual
            List<EntradaDeMercadoria> produtoEstoque = listaMercado.stream()
                    .filter(linha -> !linha.equals(entradaDeMercadoria))
                    .collect(Collectors.toList());


            if (listaMercado.size() > produtoEstoque.size()) {

                // Item já existe: consolida quantidades e reescreve o estoque
                Optional<EntradaDeMercadoria> produto = listaMercado.stream()
                        .filter(linha -> linha.equals(entradaDeMercadoria))
                        .findFirst();

                EntradaDeMercadoria produtoNovo = produto.get();
                entradaDeMercadoria.atualizandoQuantidadePacote(produtoNovo.getQuantidadePacotesEntrada());
                List<EntradaDeMercadoria> novoEstoque = produtoEstoque.stream().collect(Collectors.toList());
                novoEstoque.add(entradaDeMercadoria);

                interProdutoDao.cadastraProduto(caminho, novoEstoque, entradaDeMercadoria);
            } else {

                // Item inédito: limpa a lista auxiliar para sinalizar anexação direta no DAO
                listaMercado.clear();
                interProdutoDao.cadastraProduto(caminho, listaMercado, entradaDeMercadoria);
            }


        }
    }

    // Retorna produtos ordenados por nome (Produto) ou por categoria (EntradaDeMercadoria quando numero == 1)
    public <T> List<?> exibirProduto(String nomeDaPasta, int numero) {


        Path caminho = CaminhosDados.caminho.resolve(nomeDaPasta).resolve(CaminhosDados.arquivoProdutoCsv);
        if (interGerenciadorDeDadosDAO.verificadorCaminhoExiste(caminho)) {
            List<String> lista = interProdutoDao.exibirProduto(caminho);

            List<EntradaDeMercadoria> listaMercado = montaListaObjetoEntradaMercadoria(lista);

            List<Produto> listraProduto = lista.stream()
                    .skip(1)
                    .map(String::strip)
                    .filter(linha -> !linha.isBlank())
                    .map(linha -> linha.split(";"))
                    .filter(linha -> linha.length >= 7)
                    .map(linha -> FabricaObj.produto(
                            LocalDate.parse(linha[0], FormataData.formatarData)
                            , Long.valueOf(linha[1])
                            , linha[2]
                            , new BigDecimal(linha[3])
                            , CategoriaDoProduto.valueOf(linha[6].strip().toUpperCase())))
                    .sorted(Comparator.comparing(Produto::getNomeProduto))
                    .collect(Collectors.toList());

            if (numero == 1) {
                return listaMercado;
            }
            return listraProduto;
        }

        return Collections.emptyList();
    }

    // Agrupa produtos com validade a vencer em até 10 dias ou estoque menor/igual a 20 pacotes
    public Set<EntradaDeMercadoria> verificacaoDoEstoque(String nomeDaPasta) {

        Path caminho = CaminhosDados.caminho.resolve(nomeDaPasta).resolve(CaminhosDados.arquivoProdutoCsv);

        if (interGerenciadorDeDadosDAO.verificadorCaminhoExiste(caminho)) {

            LocalDate hoje = LocalDate.now();

            List<String> estoque = interGerenciadorDeDadosDAO.leitorDeArquivo(caminho);

            List<EntradaDeMercadoria> listaMercado = montaListaObjetoEntradaMercadoria(estoque);

            // Critério 1: vencimento próximo (inclui vencidos e até 10 dias restantes)
            List<EntradaDeMercadoria> produtoAtencao1 = listaMercado.stream()
                    .filter(linha -> {
                        LocalDate validade = linha.getProduto().getDataValidade();
                        long diasAteVencer = ChronoUnit.DAYS.between(hoje, validade);
                        return diasAteVencer <= 10;
                    })
                    .collect(Collectors.toList());

            // Critério 2: estoque baixo
            List<EntradaDeMercadoria> produtoAtencao2 = listaMercado.stream()
                    .filter(linha -> linha.getQuantidadePacotesEntrada() <= 20)
                    .collect(Collectors.toList());

            // LinkedHashSet preserva a ordem de inserção e evita duplicatas
            Set<EntradaDeMercadoria> produtoAtencao = new LinkedHashSet<>();
            produtoAtencao.addAll(produtoAtencao1);
            produtoAtencao.addAll(produtoAtencao2);


            return produtoAtencao;
        }
        return Collections.emptySet();
    }

    // Converte linhas CSV em objetos EntradaDeMercadoria ordenados por categoria
    public List<EntradaDeMercadoria> montaListaObjetoEntradaMercadoria(List<String> lista) {

        List<EntradaDeMercadoria> listaMercado = lista.stream()
                .skip(1)
                .map(String::strip)
                .filter(linha -> !linha.isBlank())
                .map(linha -> linha.split(";"))
                .filter(linha -> linha.length >= 7)
                .map(linha -> FabricaObj.entradaDeMercadoria(
                        new Produto(LocalDate.parse(linha[0], FormataData.formatarData)
                                , Long.valueOf(linha[1])
                                , linha[2]
                                , new BigDecimal(linha[3])
                                , CategoriaDoProduto.valueOf(linha[6].strip().toUpperCase()))
                        , Integer.valueOf(linha[4])
                        , new BigDecimal(linha[5])))
                .sorted(Comparator.comparing(linha -> linha.getProduto().getCategoriaDoProduto()))
                .collect(Collectors.toList());

        return Collections.emptyList();
    }

}
