package vault;

public class VaultFormat {

    public static final byte VERSION = 1;
    public static final byte ALGO_ECB = 1;
    public static final byte ALGO_GCM = 2;

    public static final int SALT_LEN = 16;
    public static final int IV_LEN = 12;
    public static final int HEADER_LEN = 1 + 1 + SALT_LEN + IV_LEN; // 30

    public byte[] buildHeader(byte algo, byte[] salt, byte[] iv) {
        if (salt.length != SALT_LEN) throw new IllegalArgumentException("salt invalido");
        if (iv.length != IV_LEN) throw new IllegalArgumentException("iv invalido");
        byte[] h = new byte[HEADER_LEN];
        h[0] = VERSION;
        h[1] = algo;
        System.arraycopy(salt, 0, h, 2, SALT_LEN);
        System.arraycopy(iv, 0, h, 2 + SALT_LEN, IV_LEN);
        return h;
    }

    public Header parseHeader(byte[] vaultBytes) {
        if (vaultBytes.length < HEADER_LEN) throw new IllegalArgumentException("arquivo muito curto");
        if (vaultBytes[0] != VERSION) throw new IllegalArgumentException("versao invalida");
        byte algo = vaultBytes[1];
        byte[] salt = new byte[SALT_LEN];
        byte[] iv = new byte[IV_LEN];
        System.arraycopy(vaultBytes, 2, salt, 0, SALT_LEN);
        System.arraycopy(vaultBytes, 2 + SALT_LEN, iv, 0, IV_LEN);
        return new Header(VERSION, algo, salt, iv);
    }

    public record Header(byte version, byte algo, byte[] salt, byte[] iv) {}
}