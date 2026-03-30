import java.util.Scanner;

public class week3_c {
    static int[][] k = { { 6, 24, 1 }, { 13, 16, 10 }, { 20, 17, 15 } };
    static int[][] ki = { { 8, 5, 10 }, { 21, 8, 21 }, { 21, 12, 8 } };

    static String run(String s, int[][] m) {
        s = s.toUpperCase().replaceAll("[^A-Z]", "");
        while (s.length() < 3) s += "X";
        s = s.substring(0, 3);
        StringBuilder r = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            int sum = 0;
            for (int j = 0; j < 3; j++) sum += m[i][j] * (s.charAt(j) - 'A');
            r.append((char) ('A' + sum % 26));
        }
        return r.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 3-letter text: ");
        String s = sc.nextLine();
        String e = run(s, k);
        System.out.println("Encrypted: " + e);
        System.out.println("Decrypted: " + run(e, ki));
    }
}
