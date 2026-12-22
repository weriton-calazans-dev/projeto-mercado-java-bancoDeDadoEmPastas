package mercado.model.entities.enumeracao;

public enum CategoriaDoProduto {
    ALIMENTOS(1,"Alimentos"),
    BEBIDAS(2,"Bebidas"),
    HORTIFRUTI(3,"Hortifruti"),
    LIMPEZA(4,"Limpeza");

    private final int codigo;
    private final String descricao;

    CategoriaDoProduto(int codigo, String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public String getDescricao() {
        return descricao;
    }

    public int getCodigo() {
        return codigo;
    }
}
