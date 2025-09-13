import java.util.Scanner;

class UsernameValidator {
    /*
     * Update the regularExpression field to match the username rules:
     * 1. Length 8-30
     * 2. Only letters, digits, underscores
     * 3. First character must be a letter
     */
    public static final String regularExpression = "^[a-zA-Z][a-zA-Z0-9_]{7,29}$";
}

public class problem23 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = Integer.parseInt(in.nextLine());
        while (n-- > 0) {
            String username = in.nextLine();
            if (username.matches(UsernameValidator.regularExpression)) {
                System.out.println("Valid");
            } else {
                System.out.println("Invalid");
            }
        }
        in.close();
    }
}
