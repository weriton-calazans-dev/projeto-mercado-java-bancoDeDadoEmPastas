package mercado.model.entities;

import java.util.Objects;

// Entidade de domínio que representa um proprietário e os dados básicos da sua loja
public class Proprietario {

    // Atributos encapsulados (privados) do proprietário e do estabelecimento
    private Integer id = null;
    private String nomeProprietario;
    private String cpf;
    private String senha;
    private String enderecoDaLoja;
    private String nomeDaLoja;

    // Construtor padrão sem argumentos
    public Proprietario() {
    }

    // Construtor completo para inicializar a entidade com todos os dados
    public Proprietario(Integer id ,String nomeProprietario, String cpf, String senha, String enderecoDaLoja, String nomeDaLoja) {
        this.id = id;
        this.nomeProprietario = nomeProprietario;
        this.cpf = cpf;
        this.senha = senha;
        this.enderecoDaLoja = enderecoDaLoja;
        this.nomeDaLoja = nomeDaLoja;
    }

    // Retorna o endereço da loja
    public String getEnderecoDaLoja() {
        return enderecoDaLoja;
    }

    // Atualiza o endereço da loja
    public void setEnderecoDaLoja(String enderecoDaLoja) {
        this.enderecoDaLoja = enderecoDaLoja;
    }

    // Retorna o nome da loja
    public String getNomeDaLoja() {
        return nomeDaLoja;
    }

    // Atualiza o nome da loja
    public void setNomeDaLoja(String nomeDaLoja) {
        this.nomeDaLoja = nomeDaLoja;
    }

    // Retorna o CPF (não possui setter para manter o identificador imutável após criação)
    public String getCpf() {
        return cpf;
    }

    // Retorna o nome do proprietário
    public String getNomeProprietario() {
        return nomeProprietario;
    }

    // Atualiza o nome do proprietário
    public void setNomeProprietario(String nomeProprietario) {
        this.nomeProprietario = nomeProprietario;
    }

    // Retorna a senha do proprietário
    public String getSenha() {
        return senha;
    }

    // Atualiza a senha do proprietário
    public void setSenha(String senha) {
        this.senha = senha;
    }

    public Integer getId(){
        return id;
    }

    // Compara dois objetos Proprietario por igualdade de conteúdo (todos os atributos)

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Proprietario that = (Proprietario) o;
        return Objects.equals(getId(), that.getId()) && Objects.equals(getNomeProprietario(), that.getNomeProprietario()) && Objects.equals(getCpf(), that.getCpf()) && Objects.equals(getEnderecoDaLoja(), that.getEnderecoDaLoja()) && Objects.equals(getNomeDaLoja(), that.getNomeDaLoja());
    }

    // Gera o código hash coerente com o método equals para uso em coleções (Set, Map)
    @Override
    public int hashCode() {
        return Objects.hash(getId(), getNomeProprietario(), getCpf(), getEnderecoDaLoja(), getNomeDaLoja());
    }

    // Monta e retorna uma representação textual formatada da entidade usando StringBuilder
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Proprietário-> ");
        sb.append(getNomeProprietario()).append('\n');
        sb.append("Cpf-> ");
        sb.append(getCpf()).append('\n');
        sb.append("Senha-> ");
        sb.append(getSenha()).append('\n');
        sb.append("Endereço da loja-> ");
        sb.append(getEnderecoDaLoja()).append('\n');
        sb.append("Nome da loja-> ");
        sb.append(getNomeDaLoja()).append('\n');

        return sb.toString();

    }
}
