import java.util.Scanner;

public class A_Way_Too_Long_Words {

    public static String f(String word) {
        return word.charAt(0) + String.valueOf(word.length() - 2) + word.charAt(word.length() - 1);
    }

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            sc.nextLine(); 
            String[] words = new String[n];
            
            for (int i = 0; i < n; i++) {
                words[i] = sc.nextLine();
            }

            for (int i = 0; i < n; i++) {
                String word = words[i];
                if (word.length() > 10) {
                    word = f(word);
                }
                System.out.println(word);
            }
        }
    }
}
