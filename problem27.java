import java.util.*;
import java.math.BigInteger;

public class problem27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read two big integers as strings
        BigInteger a = new BigInteger(sc.nextLine());
        BigInteger b = new BigInteger(sc.nextLine());

        // Addition
        BigInteger sum = a.add(b);

        // Multiplication
        BigInteger product = a.multiply(b);

        // Print results
        System.out.println(sum);
        System.out.println(product);

        sc.close();
    }
}
