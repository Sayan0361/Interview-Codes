
import java.util.Scanner;

// Input: a = [1,1,1,2,3,5,5,5] , n = 8
// Task: Whenever a number repeats consecutively, replace the middle occurrence of
// that number with the count of repetitions.
// Output: a = [1,3,1,2,3,5,3,5]

public class MiddleDuplicate {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int arr[] = new int[n];
            for(int i = 0; i < n; i++){
                arr[i] = sc.nextInt();
            }
            
            int i = 0;
            while(i < n) {
                int j = i + 1;
                int count = 1;
                while(j < n && arr[i] == arr[j] ) {
                    j++;
                    count++;
                }
                if(count >= 2){
                    int mid = (j + i)/2;
                    arr[mid] = count;
                }
                i = j;
            }
            for(int a: arr){
                System.out.print(a + " ");
            }
        }
    }
}
