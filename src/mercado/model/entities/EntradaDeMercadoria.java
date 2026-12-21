package mercado.model.entities;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

import static mercado.util.FormataData.formatarData;

public class EntradaDeMercadoria {
    private Produto produto;
    private Integer quantidadePacotesEntrada;
    private BigDecimal precoDaCompra;


    public EntradaDeMercadoria(Produto produto, Integer quantidadePacotesEntrada,BigDecimal precoDaCompra) {
        this.produto = produto;
        this.quantidadePacotesEntrada = quantidadePacotesEntrada;
        this.precoDaCompra = precoDaCompra;
    }

    public BigDecimal getPrecoDaCompra() {
        return precoDaCompra;
    }

    public Produto getProduto() {
        return produto;
    }

    public Integer getQuantidadePacotesEntrada() {
        return quantidadePacotesEntrada;
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append(getProduto().getNomeProduto()).append(" / ");
        sb.append(getProduto().getDataValidade()).append(" / ");
        sb.append(getProduto().getCodigoDeBarra()).append(" / ");
        sb.append(getProduto().getPrecoDeVenda()).append(" / ");
        sb.append(getProduto().getCategoriaDoProduto()).append(" / ");
        sb.append(getQuantidadePacotesEntrada()).append(" / ");
        sb.append(getPrecoDaCompra()).append(" / ").append('\n');

        return sb.toString();
    }
}
