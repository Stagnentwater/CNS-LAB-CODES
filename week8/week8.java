import java.math.BigInteger;
import java.util.Scanner;

public class week8 {
    static BigInteger getE(BigInteger phi) {
        for (BigInteger e = BigInteger.TWO; e.compareTo(phi) < 0; e = e.add(BigInteger.ONE))
            if (phi.gcd(e).equals(BigInteger.ONE)) return e;
        return BigInteger.ZERO;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter prime p: ");
        BigInteger p = sc.nextBigInteger();
        System.out.print("Enter prime q: ");
        BigInteger q = sc.nextBigInteger();

        BigInteger n = p.multiply(q);
        BigInteger phi = p.subtract(BigInteger.ONE).multiply(q.subtract(BigInteger.ONE));
        BigInteger e = getE(phi), d = e.modInverse(phi);

        System.out.println("Public Key: (" + e + ", " + n + ")");
        System.out.println("Private Key: (" + d + ", " + n + ")");
    }
}
