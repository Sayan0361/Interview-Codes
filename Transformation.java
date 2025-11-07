import java.util.Scanner;

// input : abbbccdeeea
// output : a#d#a
// replace repeated chars with #
public class Transformation {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){
            String st = sc.nextLine();
            StringBuilder result = new StringBuilder();
            
            int i = 0;
            while (i < st.length()) {
                char current = st.charAt(i);
                int j = i + 1;
                
                // Find how many consecutive same characters
                while (j < st.length() && st.charAt(j) == current) {
                    j++;
                }
                
                // If 2 or more consecutive same characters, add #
                // But only if last character wasn't also #
                if (j - i >= 2) {
                    if (result.length() == 0 || result.charAt(result.length() - 1) != '#') {
                        result.append("#");
                    }
                } else {
                    // Single character, add as is
                    result.append(current);
                }
                
                i = j; // Move to next different character
            }
            
            System.out.println(result.toString());
        }
    }
}