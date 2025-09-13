import java.util.Scanner;

public class problem16 {

    static boolean isAnagram(String a, String b) {
        // Convert both strings to lowercase
        a = a.toLowerCase();
        b = b.toLowerCase();

        // If lengths are different, they can't be anagrams
        if (a.length() != b.length()) {
            return false;
        }

        // Count character frequencies
        int[] count = new int[26]; // for 26 letters

        for (int i = 0; i < a.length(); i++) {
            count[a.charAt(i) - 'a']++;
            count[b.charAt(i) - 'a']--;
        }

        // If all counts are zero, they are anagrams
        for (int c : count) {
            if (c != 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String a = scan.next();
        String b = scan.next();
        scan.close();
        
        boolean ret = isAnagram(a, b);
        System.out.println(ret ? "Anagrams" : "Not Anagrams");
    }
}