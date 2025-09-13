import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.PatternSyntaxException;

public class problem18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine()); // number of test cases

        for (int i = 0; i < n; i++) {
            String pattern = sc.nextLine();
            if (isValidRegex(pattern)) {
                System.out.println("Valid");
            } else {
                System.out.println("Invalid");
            }
        }
        sc.close();
    }

    // Method to check if a regex is valid
    public static boolean isValidRegex(String pattern) {
        try {
            Pattern.compile(pattern); // Try to compile the regex
            return true;              // If no exception, it's valid
        } catch (PatternSyntaxException e) {
            return false;             // If exception occurs, it's invalid
        }
    }
}
