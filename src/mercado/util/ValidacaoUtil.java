package mercado.util;

// Classe utilitária com expressões regulares (regex) e métodos estáticos para validar entradas
public class ValidacaoUtil {

    // Aceita letras (incluindo acentos) e espaços, com pelo menos 2 caracteres
    private static final String regraNome = "^[a-zA-ZÀ-ÿ ]{2,}$";

    // Aceita exatamente 9 dígitos, um hífen e 2 dígitos (ex.: 123456789-00)
    private static final String regraCpf = "^[0-9]{9}-[0-9]{2}$";

    // Aceita DDD de 2 dígitos seguidos de 9 dígitos (ex.: 81999999999)
    private static final String regraNumeroCelular = "^([0-9]{2})[0-9]{9}$";

    // Aceita letras (maiúsculas/minúsculas) e números, com no mínimo 6 caracteres
    private static final String regraSenha = "^[0-9A-Za-z]{6,}$";

    // Valida o formato "rua: ..., número: ..., bairro: ..., cidade: ..." com espaços opcionais após ':' e ','
    private static final String regraEnderecoDaLoja =
            "(?i)^rua:\\s*[a-zA-ZÀ-ÿ0-9 .'-]+,\\s*n[uú]mero:\\s*[0-9a-zA-Z/-]+,\\s*bairro:\\s*[a-zA-ZÀ-ÿ0-9 .'-]+,\\s*cidade:\\s*[a-zA-ZÀ-ÿ0-9 .'-]+$";

    private static final String regraEntradaUsuario = "^[0-9]{1}$";

    private static final String regraDataDeValidade =
            "^(0[1-9]|[12][0-9]|3[01])/(0[1-9]|1[0-2])/\\d{4}$";

    private static final String regraApenasNumero = "^[0-9]+$";

    private static final String regraPreco = "^(?!0+(?:\\.0{1,2})?$)(0|[1-9]\\d*)(\\.\\d{1,2})?$";

    private static final String regraCategoria = "^(ALIMENTOS|LIMPEZA|BEBIDAS|HORTIFRUTI)$";


    public static Boolean validarEntradaUsuario (String entrada){
        return entrada != null && entrada.strip().matches(regraEntradaUsuario);
    }

    // Valida se o nome atende à regra de letras e espaços
    public static Boolean validarNome(String nome){
        return nome != null && nome.strip().matches(regraNome);
    }

    // Valida se o CPF segue o padrão de 9 dígitos, hífen e 2 dígitos
    public static Boolean validarCpf(String cpf){
        return cpf != null && cpf.strip().matches(regraCpf);
    }

    // Valida se o celular possui 2 dígitos de DDD + 9 dígitos de número
    public static Boolean validarNumeroCelular(String numeroCelular){
        return numeroCelular != null && numeroCelular.strip().matches(regraNumeroCelular);
    }

    // Valida se a senha contém ao menos 6 caracteres alfanuméricos
    public static Boolean validarSenha(String senha){
        return senha != null && senha.strip().matches(regraSenha);
    }

    // Valida se o endereço da loja corresponde ao formato estruturado esperado
    public static Boolean validarEnderecoDaLoja(String enderecoDaLoja){
        return enderecoDaLoja != null && enderecoDaLoja.strip().matches(regraEnderecoDaLoja);
    }

    public static Boolean validarData(String data){
        return data != null && data.strip().matches(regraDataDeValidade);
    }

    public static Boolean validarApenasNumero(String codigo){
        return codigo != null && codigo.strip().matches(regraApenasNumero);
    }

    public static Boolean validarPreco(String preco){
        return preco != null && preco.strip().matches(regraPreco);
    }

    public static Boolean validarCategoria(String categoria){
        return categoria != null && categoria.strip().toUpperCase().matches(regraCategoria);
    }
}
