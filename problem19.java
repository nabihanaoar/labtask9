import java.util.Scanner;
import java.util.regex.Pattern;

// MyRegex class (non-public)
class MyRegex {
    // Regex pattern for a valid IP address
    String pattern = "((25[0-5]|2[0-4][0-9]|1[0-9]{2}|[0-9]{1,3})\\.){3}"
                   + "(25[0-5]|2[0-4][0-9]|1[0-9]{2}|[0-9]{1,3})";
}

public class problem19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        MyRegex regex = new MyRegex(); // instantiate regex object

        while (sc.hasNextLine()) {
            String ip = sc.nextLine();
            boolean isValid = Pattern.matches(regex.pattern, ip);
            System.out.println(isValid);
        }

        sc.close();
    }
}
