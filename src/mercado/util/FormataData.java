package mercado.util;

import java.time.format.DateTimeFormatter;

// Centraliza os formatadores de data e hora usados na aplicação
public class FormataData {

    // Formato extenso para registro de data/hora
    public static DateTimeFormatter formatarHora = DateTimeFormatter.ofPattern("EEEE, dd 'de' MMMM 'de' yyyy 'ás' HH:mm:ss");

    // Formato padrão brasileiro (dd/MM/yyyy) para datas
    public static DateTimeFormatter formatarData = DateTimeFormatter.ofPattern("dd/MM/yyyy");

}
