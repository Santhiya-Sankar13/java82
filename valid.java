
import java.util.Scanner;

public class valid {
    private static int[] counts;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter string1:");
        String s = sc.nextLine();

        System.out.println("Enter string2:");
        String t = sc.nextLine();

        counts = new int[26];
        if (s.length() != t.length()) {
            System.out.println(false);
            sc.close();
            return;
        }
        for (int i = 0; i < s.length(); i++) {
            counts[s.charAt(i) - 'a']++;
        }
        for (int i = 0; i < t.length(); i++) {
            counts[t.charAt(i) - 'a']--;
        }
        for (int i = 0; i < 26; i++) {
            if (extracted(i)) {
                System.out.println(false);
                sc.close();
                return;
            }
        }

        System.out.println(true);
        sc.close();
    }

    private static boolean extracted(int i) {
        return counts[i] != 0;
    }
}
