package vault;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

public class CryptoService {

    // FALHA 1: chave hardcoded no codigo
    private static final byte[] HARDCODED_KEY =
        "minhasenha123456".getBytes(StandardCharsets.UTF_8);

    // FALHA 3: IV fixo (todos zeros)
    private static final byte[] FIXED_IV = new byte[VaultFormat.IV_LEN];

    // FALHA 4: sem salt (todos zeros)
    private static final byte[] EMPTY_SALT = new byte[VaultFormat.SALT_LEN];

    public byte[] encrypt(byte[] plaintext, char[] password) {
        try {
            // FALHA 2: AES/ECB (modo inseguro)
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            SecretKeySpec key = new SecretKeySpec(HARDCODED_KEY, "AES");
            cipher.init(Cipher.ENCRYPT_MODE, key);
            byte[] ciphertext = cipher.doFinal(plaintext);

            byte[] header = new VaultFormat().buildHeader(VaultFormat.ALGO_ECB, EMPTY_SALT, FIXED_IV);
            byte[] result = new byte[header.length + ciphertext.length];
            System.arraycopy(header, 0, result, 0, header.length);
            System.arraycopy(ciphertext, 0, result, header.length, ciphertext.length);
            return result;
        } catch (Exception e) {
            // FALHA 7: stack trace exposto
            e.printStackTrace();
            throw new RuntimeException("Erro ao criptografar");
        }
    }

    public byte[] decrypt(byte[] vaultBytes, char[] password) {
        try {
            byte[] ciphertext = Arrays.copyOfRange(vaultBytes, VaultFormat.HEADER_LEN, vaultBytes.length);
            Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
            SecretKeySpec key = new SecretKeySpec(HARDCODED_KEY, "AES");
            cipher.init(Cipher.DECRYPT_MODE, key);
            return cipher.doFinal(ciphertext);
        } catch (Exception e) {
            // FALHA 7
            e.printStackTrace();
            throw new RuntimeException("Erro ao descriptografar");
        }
    }
}