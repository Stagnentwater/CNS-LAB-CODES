import java.util.Scanner;

public class week9 {
    static int modPow(int a, int b, int m) {
        int r = 1;
        while (b-- > 0) r = r * a % m;
        return r;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter p: ");
        int p = sc.nextInt();
        System.out.print("Enter g: ");
        int g = sc.nextInt();
        System.out.print("Enter Alice secret: ");
        int a = sc.nextInt();
        System.out.print("Enter Bob secret: ");
        int b = sc.nextInt();

        int A = modPow(g, a, p), B = modPow(g, b, p);
        int s1 = modPow(B, a, p), s2 = modPow(A, b, p);

        System.out.println("Alice public key: " + A);
        System.out.println("Bob public key: " + B);
        System.out.println(s1 == s2 ? "Shared key: " + s1 : "Key exchange failed");
    }
}
