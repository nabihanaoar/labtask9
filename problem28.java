import java.util.*;

public class problem28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Read the size of the array
        int n = sc.nextInt();

        // Create an array capable of holding n integers
        int[] arr = new int[n];

        // Read n integers and store them sequentially in the array
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Locked code prints each element of the array
        for (int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }

        sc.close();
    }
}

