
import java.util.HashSet;
import java.util.Scanner;

public class A_Boy_or_Girl{
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){
            String name = sc.nextLine();
            HashSet<Character> set = new HashSet<>();
            for(Character ch:name.toCharArray()){
                set.add(ch);
            }
            if(set.size() % 2 == 0) {
                System.out.println("CHAT WITH HER!");
            }
            else{
                System.out.println("IGNORE HIM!");
            }
        }
    }
}