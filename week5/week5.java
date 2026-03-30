import java.util.Base64;
import java.util.Scanner;
import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;

public class week5 {
    static String run(String s, String k, int mode) throws Exception {
        Cipher c = Cipher.getInstance("Blowfish");
        c.init(mode, new SecretKeySpec(k.getBytes(), "Blowfish"));
        return mode == Cipher.ENCRYPT_MODE
                ? Base64.getEncoder().encodeToString(c.doFinal(s.getBytes()))
                : new String(c.doFinal(Base64.getDecoder().decode(s)));
    }

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String s = sc.nextLine();
        System.out.print("Enter key: ");
        String k = sc.nextLine();
        String e = run(s, k, Cipher.ENCRYPT_MODE);
        System.out.println("Encrypted: " + e);
        System.out.println("Decrypted: " + run(e, k, Cipher.DECRYPT_MODE));
    }
}
