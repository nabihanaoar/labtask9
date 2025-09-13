
    import java.util.*;
import java.math.BigDecimal;

public class problem22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());
        String[] arr = new String[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextLine();
        }

        // Sort array using BigDecimal comparison in descending order
        Arrays.sort(arr, new Comparator<String>() {
            @Override
            public int compare(String a, String b) {
                BigDecimal numA = new BigDecimal(a);
                BigDecimal numB = new BigDecimal(b);
                return numB.compareTo(numA); // descending
            }
        });

        // Print sorted array preserving original format
        for (String s : arr) {
            System.out.println(s);
        }

        sc.close();
    }
}


