import java.util.Scanner;

public class week3_a {
    static String shift(String s, int k) {
        StringBuilder r = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isUpperCase(c)) r.append((char) ('A' + (c - 'A' + k + 26) % 26));
            else if (Character.isLowerCase(c)) r.append((char) ('a' + (c - 'a' + k + 26) % 26));
            else r.append(c);
        }
        return r.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String s = sc.nextLine();
        System.out.print("Enter key: ");
        int k = sc.nextInt();
        String e = shift(s, k);
        System.out.println("Encrypted: " + e);
        System.out.println("Decrypted: " + shift(e, -k));
    }
}
