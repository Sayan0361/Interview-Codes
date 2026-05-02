// String s like “1100”
// Make it “1010” or “0101”
// Return minimum flips.

import java.util.Scanner;

public class MinFlips {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){
            String s = sc.nextLine();
            int flips0 = 0;
            int flips1 = 1;
            for (int i = 0; i < s.length(); i++) {
                char expected0 = (i % 2 == 0) ? '0' : '1';
                char expected1 = (i % 2 == 0) ? '1' : '0';
                char ch = s.charAt(i);
                if(ch == expected0) flips0++;
                if(ch == expected1) flips1++;
            }

            System.out.println(Math.min(flips0, flips1));
        }
    }
}
