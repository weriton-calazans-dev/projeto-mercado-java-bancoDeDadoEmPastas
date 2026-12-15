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

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public Integer getQuantidadePacotesEntrada() {
        return quantidadePacotesEntrada;
    }

    @Override
    public String toString() {
        return "EntradaDeMercadoria{" +
                "precoDaCompra=" + precoDaCompra +
                ", produto=" + produto +
                ", quantidadePacotesEntrada=" + quantidadePacotesEntrada +
                '}';
    }
}
