import java.util.Scanner;

public class problem15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String A = sc.next();  // input string
        sc.close();

        // Reverse the string
        String rev = new StringBuilder(A).reverse().toString();

        // Check palindrome
        if (A.equals(rev)) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }
    }
}