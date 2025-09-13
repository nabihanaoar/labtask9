import java.util.*;

public class problem21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();  // input integer

        // Convert the integer to a string
        String s = Integer.toString(n);

        // Check if the conversion is correct
        if (n == Integer.parseInt(s)) {
            System.out.println("Good job");
        } else {
            System.out.println("Wrong answer");
        }

        sc.close();
    }
}