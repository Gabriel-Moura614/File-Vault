package vault;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final FileService fileService = new FileService();
    private static final CryptoService crypto = new CryptoService();

    public static void main(String[] args) {
        if (args.length == 0) { printUsage(); return; }
        String command = args[0];
        String[] rest = Arrays.copyOfRange(args, 1, args.length);
        try {
            switch (command) {
                case "encrypt" -> handleEncrypt(rest);
                case "decrypt" -> handleDecrypt(rest);
                case "list"    -> handleList();
                case "info"    -> handleInfo(rest);
                default        -> printUsage();
            }
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private static void handleEncrypt(String[] args) throws IOException {
        if (args.length < 1) { printUsage(); return; }
        Path in = Paths.get(args[0]);
        if (!in.toFile().exists()) { System.out.println("Arquivo nao encontrado: " + in); return; }
        char[] password = readPassword();
        byte[] vaultBytes = crypto.encrypt(fileService.read(in), password);
        Path out = Paths.get(in.toString() + ".vault");
        fileService.write(out, vaultBytes);
        System.out.println("Arquivo criptografado: " + out);
    }

    private static void handleDecrypt(String[] args) throws IOException {
        if (args.length < 1) { printUsage(); return; }
        Path in = Paths.get(args[0]);
        if (!in.toFile().exists()) { System.out.println("Arquivo nao encontrado: " + in); return; }
        char[] password = readPassword();
        byte[] plaintext = crypto.decrypt(fileService.read(in), password);
        String name = in.toString();
        Path out = Paths.get(name.endsWith(".vault") ? name.substring(0, name.length() - 6) : name + ".dec");
        fileService.write(out, plaintext);
        System.out.println("Arquivo restaurado: " + out);
    }

    private static void handleList() throws IOException {
        List<Path> vaults = fileService.listVaults(Paths.get("."));
        if (vaults.isEmpty()) { System.out.println("Nenhum arquivo .vault encontrado."); return; }
        for (Path p : vaults) System.out.println(p.getFileName() + "  (" + p.toFile().length() + " bytes)");
    }

    private static void handleInfo(String[] args) throws IOException {
        if (args.length < 1) { printUsage(); return; }
        Path in = Paths.get(args[0]);
        if (!in.toFile().exists()) { System.out.println("Arquivo nao encontrado: " + in); return; }
        VaultFormat.Header h = new VaultFormat().parseHeader(fileService.readHeader(in, VaultFormat.HEADER_LEN));
        System.out.println("Arquivo:    " + in);
        System.out.println("Versao:     " + h.version());
        System.out.println("Algoritmo:  " + (h.algo() == VaultFormat.ALGO_ECB ? "AES/ECB" : "AES/GCM"));
        System.out.println("Tamanho:    " + in.toFile().length() + " bytes");
    }

    // FALHA 6: senha visivel no terminal
    private static char[] readPassword() {
        System.out.print("Senha: ");
        return scanner.nextLine().toCharArray();
    }

    private static void printUsage() {
        System.out.println("Uso:");
        System.out.println("  java -cp out vault.Main encrypt <arquivo>");
        System.out.println("  java -cp out vault.Main decrypt <arquivo>.vault");
        System.out.println("  java -cp out vault.Main list");
        System.out.println("  java -cp out vault.Main info <arquivo>.vault");
    }
}