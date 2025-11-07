// HoUse
// output: house

import java.util.Scanner;

public class A_Word{
    public static String process(String s){
        int upper = 0;
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(Character.isUpperCase(ch)) upper++;
        }
        int lower = s.length() - upper;
        if(upper > lower){
            s = s.toUpperCase();
        }
        else{
            s = s.toLowerCase();
        }
        return s;
    }
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){
            String s = sc.nextLine();
            s = process(s);
            System.out.println(s);
        }
    }
}