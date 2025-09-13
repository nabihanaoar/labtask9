import java.util.*;

public class problem26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); // number of lines

        // Create a list of ArrayLists
        ArrayList<ArrayList<Integer>> lines = new ArrayList<>();

        // Read each line
        for (int i = 0; i < n; i++) {
            int d = sc.nextInt(); // number of integers in this line
            ArrayList<Integer> nums = new ArrayList<>();
            for (int j = 0; j < d; j++) {
                nums.add(sc.nextInt());
            }
            lines.add(nums);
        }

        int q = sc.nextInt(); // number of queries

        // Process queries
        for (int i = 0; i < q; i++) {
            int x = sc.nextInt(); // line number (1-based)
            int y = sc.nextInt(); // position in line (1-based)

            if (x <= lines.size() && x > 0) {
                ArrayList<Integer> nums = lines.get(x - 1);
                if (y <= nums.size() && y > 0) {
                    System.out.println(nums.get(y - 1));
                } else {
                    System.out.println("ERROR!");
                }
            } else {
                System.out.println("ERROR!");
            }
        }

        sc.close();
    }
}
