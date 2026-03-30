import java.security.MessageDigest;
import java.util.Scanner;

public class week10 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        byte[] b = MessageDigest.getInstance("SHA-1").digest(sc.nextLine().getBytes());
        StringBuilder s = new StringBuilder();
        for (byte x : b) s.append(String.format("%02X", x));
        System.out.println("SHA-1: " + s);
    }
}
