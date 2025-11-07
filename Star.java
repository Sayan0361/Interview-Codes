
import java.util.Scanner;

// when n = 6
// ++++++
//  ++++
//   ++

// when n = 8
// ++++++++
//  ++++++
//   ++++
//    ++

public class Star {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            for(int rows = 0; rows < n/2; rows++){
                for(int spaces = 0; spaces < rows; spaces++){
                    System.out.print(" ");
                }
                for(int plus = 0; plus < n - 2 * rows; plus++){
                    System.out.print("+");
                }
                System.out.println();
            }
        }
    }
}