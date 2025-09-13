import java.util.*;
import java.util.regex.*;

public class problem24 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());

        while (n-- > 0) {
            String line = sc.nextLine();
            boolean found = false;

            // Regex to match <tag>content</tag>
            Pattern p = Pattern.compile("<(.+?)>([^<>]+)</\\1>");
            Matcher m = p.matcher(line);

            while (m.find()) {
                System.out.println(m.group(2)); // print content inside valid tags
                found = true;
            }

            if (!found) {
                System.out.println("None");
            }
        }

        sc.close();
    }
}