import java.util.*;
import java.math.BigInteger;

public class problem29 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();

        // Create a BigInteger from the input
        BigInteger n = new BigInteger(input);

        // Check primality with high certainty
        // certainty = 10 is usually enough for practical purposes
        if (n.isProbablePrime(10)) {
            System.out.println("prime");
        } else {
            System.out.println("not prime");
        }

        sc.close();
    }
}