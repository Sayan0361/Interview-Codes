import java.util.Scanner;

// Input: bbaayybx
// Output: b2a2y2b1x1

public class StringCompression {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            String st = sc.nextLine();
            StringBuilder ans = new StringBuilder();
            
            int i = 0;
            while (i < st.length()) {
                char ch = st.charAt(i);
                int count = 1;

                // Count consecutive same characters
                while (i + 1 < st.length() && st.charAt(i + 1) == ch) {
                    count++;
                    i++;
                }

                ans.append(ch).append(count);
                i++;
            }

            System.out.println(ans.toString());
        }
    }
}
