import java.util.Scanner;

public class week3_b {
    static String a = "abcdefghijklmnopqrstuvwxyz";
    static String b = "zyxwvutsrqponmlkjihgfedcba";

    static String map(String s, String x, String y) {
        StringBuilder r = new StringBuilder();
        for (char c : s.toLowerCase().toCharArray()) {
            int i = x.indexOf(c);
            r.append(i < 0 ? c : y.charAt(i));
        }
        return r.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String s = sc.nextLine();
        String e = map(s, a, b);
        System.out.println("Encrypted: " + e);
        System.out.println("Decrypted: " + map(e, b, a));
    }
}
