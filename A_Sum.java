
import java.util.Arrays;
import java.util.Scanner;

public class A_Sum {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){

            int t = sc.nextInt();
            while(t!=0){
                int nums[] = new int[3];
                for (int i = 0; i < 3; i++) {
                    nums[i] = sc.nextInt();
                }
                Arrays.sort(nums);
                if(nums[0] + nums[1] == nums[2]){
                    System.out.println("YES");
                }
                else{
                    System.out.println("NO");
                }
                t--;
            }
            
        }
    }
}