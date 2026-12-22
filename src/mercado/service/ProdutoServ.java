package mercado.service;

import mercado.fabrica.FabricaObj;
import mercado.interfaces.InterGerenciadorDeDadosDAO;
import mercado.interfaces.InterProdutoServ;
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
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class ProdutoServ implements InterProdutoServ {

    InterGerenciadorDeDadosDAO interGerenciadorDeDadosDAO;
    InterProdutoDao interProdutoDao;


    public ProdutoServ(InterGerenciadorDeDadosDAO interGerenciadorDeDadosDAO,InterProdutoDao interProdutoDao){
        this.interGerenciadorDeDadosDAO = interGerenciadorDeDadosDAO;
        this.interProdutoDao = interProdutoDao;

    }

    public void adicionarProdutoExistente(String nomeDaPasta){
        Path caminho = CaminhosDados.arquivoProdutoProntoCsv;

        if(interGerenciadorDeDadosDAO.verificadorCaminhoExiste(caminho)){

            if (interGerenciadorDeDadosDAO.verificadorCaminhoExiste(
                    CaminhosDados.caminho.resolve(nomeDaPasta).resolve(CaminhosDados.arquivoProdutoCsv))) {
               interProdutoDao.adicionarProdutoExistente(nomeDaPasta);
            }
        }
    }

    public void adicionarProduto(EntradaDeMercadoria entradaDeMercadoria,Optional<Proprietario> proprietario){

        String idProprietario = String.valueOf(proprietario.get().getId());
        String nomeProprietario = proprietario.get().getNomeProprietario();

        Path caminho = CaminhosDados.caminho.resolve(idProprietario + "_" + nomeProprietario).resolve(CaminhosDados.arquivoProdutoCsv);

        if(interGerenciadorDeDadosDAO.verificadorCaminhoExiste(caminho)){
                interProdutoDao.cadastraProduto(caminho,interGerenciadorDeDadosDAO.montarLinhaProduto(entradaDeMercadoria));

        }
    }

    public  <T> List<?> exibirProduto(String nomeDaPasta, int numero){


        Path caminho = CaminhosDados.caminho.resolve(nomeDaPasta).resolve(CaminhosDados.arquivoProdutoCsv);
        if (interGerenciadorDeDadosDAO.verificadorCaminhoExiste(caminho)){
            List<String> lista = interProdutoDao.exibirProduto(caminho);
           List<EntradaDeMercadoria> listaMercado = lista.stream()
                    .skip(1)
                    .map(String::strip)
                    .filter(linha -> !linha.isBlank())
                    .map(linha -> linha.split(";"))
                    .filter(linha -> linha.length >= 7)
                    .map(linha -> FabricaObj.entradaDeMercadoria(
                            new Produto(LocalDate.parse(linha[0], FormataData.formatarData)
                            ,Long.valueOf(linha[1])
                                    ,linha[2]
                                    , new BigDecimal(linha[3])
                                    , CategoriaDoProduto.valueOf(linha[6].strip().toUpperCase()))
                            ,Integer.valueOf(linha[4])
                            ,new BigDecimal(linha[5])))
                    .sorted(Comparator.comparing(linha -> linha.getProduto().getCategoriaDoProduto()))
                    .toList();

           List<Produto> listraProduto = lista.stream()
                    .skip(1)
                    .map(String::strip)
                    .filter(linha -> !linha.isBlank())
                    .map(linha -> linha.split(";"))
                    .filter(linha -> linha.length >= 7)
                    .map(linha -> FabricaObj.produto(
                            LocalDate.parse(linha[0], FormataData.formatarData)
                                    ,Long.valueOf(linha[1])
                                    ,linha[2]
                                    , new BigDecimal(linha[3])
                                    , CategoriaDoProduto.valueOf(linha[6].strip().toUpperCase())))
                    .sorted(Comparator.comparing(Produto::getNomeProduto))
                    .toList();

            if (numero == 1) {
                return listaMercado;
            }
            return listraProduto;
        }

        return null;

    }
}
