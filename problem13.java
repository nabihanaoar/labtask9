import java.util.*;

public class problem13 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String S = in.next();
        int start = in.nextInt();
        int end = in.nextInt();
        in.close();

        // Print substring from start (inclusive) to end (exclusive)
        System.out.println(S.substring(start, end));
    }
}