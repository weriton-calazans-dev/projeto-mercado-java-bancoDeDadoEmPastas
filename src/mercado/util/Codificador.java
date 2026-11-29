package mercado.util;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.SecureRandom;
import java.util.Base64;


public class Codificador {

    // Configurações do algoritmo PBKDF2 nativo do Java
    private static final String ALGORITHM = "PBKDF2WithHmacSHA256";
    private static final int ITERATIONS = 65536; // Número de iterações (deixa o hash mais lento e seguro)
    private static final int KEY_LENGTH = 256;    // Tamanho da chave em bits
    private static final int SALT_LENGTH = 16;    // Tamanho do salt em bytes

    /**
     * Gera um hash seguro para a senha combinada com um salt aleatório.
     */
    public static String codificaSenha (String password) {
        try {
            // 1. Gerar um Salt aleatório
            SecureRandom random = new SecureRandom();
            byte[] salt = new byte[SALT_LENGTH];
            random.nextBytes(salt);

            // 2. Aplicar o algoritmo PBKDF2
            PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, ITERATIONS, KEY_LENGTH);
            SecretKeyFactory factory = SecretKeyFactory.getInstance(ALGORITHM);
            byte[] hash = factory.generateSecret(spec).getEncoded();

            // 3. Juntar o Salt e o Hash em uma única String para salvar no banco
            // Formato resultante: "saltEmBase64:hashEmBase64"
            String saltBase64 = Base64.getEncoder().encodeToString(salt);
            String hashBase64 = Base64.getEncoder().encodeToString(hash);

            return saltBase64 + ":" + hashBase64;

        } catch (Exception e) {
            throw new RuntimeException("Erro ao gerar o hash da senha", e);
        }
    }

    /**
     * Verifica se a senha digitada confere com o hash salvo no banco.
     */
    public static boolean verificaSenha (String password, String storedData) {
        try {
            // 1. Separar o Salt e o Hash salvos
            String[] parts = storedData.split(":");
            byte[] salt = Base64.getDecoder().decode(parts[0]);
            byte[] storedHash = Base64.getDecoder().decode(parts[1]);

            // 2. Rodar o mesmo algoritmo na senha digitada usando o MESMO salt
            PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, ITERATIONS, KEY_LENGTH);
            SecretKeyFactory factory = SecretKeyFactory.getInstance(ALGORITHM);
            byte[] testHash = factory.generateSecret(spec).getEncoded();

            // 3. Comparar o hash gerado com o hash armazenado de forma segura (evita Timing Attack)
            int diff = storedHash.length ^ testHash.length;
            for (int i = 0; i < storedHash.length && i < testHash.length; i++) {
                diff |= storedHash[i] ^ testHash[i];
            }
            return diff == 0;

        } catch (Exception e) {
            return false;
        }
    }


}
