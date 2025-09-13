import java.util.Scanner;
import java.util.regex.Pattern;

// Non-public class for IP regex
class MyRegex {
    // Regex pattern to validate an IP address
    String pattern = "((25[0-5]|2[0-4][0-9]|1[0-9]{2}|[0-9]{1,3})\\.){3}"
                   + "(25[0-5]|2[0-4][0-9]|1[0-9]{2}|[0-9]{1,3})";
}

// Main class must be public and match filename (Solution.java)
public class problem20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MyRegex regex = new MyRegex(); // Create regex object

        // Read each line and check if it is a valid IP
        while (sc.hasNextLine()) {
            String ip = sc.nextLine();
            boolean isValid = Pattern.matches(regex.pattern, ip);
            System.out.println(isValid);
        }

        sc.close();
    }
}
