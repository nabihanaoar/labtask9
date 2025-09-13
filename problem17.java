import java.util.Scanner;

public class problem17 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String s = scan.nextLine();
        scan.close();

        // Remove leading/trailing spaces
        s = s.trim();

        // Handle empty string case
        if (s.isEmpty()) {
            System.out.println(0);
            return;
        }

        // Split string into tokens using non-alphabetic characters as delimiters
        String[] tokens = s.split("[^A-Za-z]+");

        // Print number of tokens
        System.out.println(tokens.length);

        // Print each token in order
        for (String token : tokens) {
            System.out.println(token);
        }
    }
}