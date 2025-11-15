
import java.util.Scanner;

// Example 1:
// Input: s=”this is an amazing program”
// Output: “program amazing an is this”

// Example 2:
// Input: s=”This is decent”
// Output: “decent is This”

public class ReverseWords {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            String st = sc.nextLine().trim();
            String words[] = st.split(" ");
            int i = 0;
            int j = words.length - 1;
            while(i <  j){
                String temp = words[i];
                words[i] = words[j];
                words[j] = temp;
                i++; j--;
            }
            System.out.println(String.join(" ", words));
        }
    }
}
