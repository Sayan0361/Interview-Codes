// You are given an array of size N.

// An array A is considered a summer array if all the even values in A are on one side and odd values are on the other side.

// You are allowed to swap two adjacent elements in A in one operation. Find the minimum swap operations required to change A into a summer array.

// Input Format

// The first line contains an integer N, denoting the number of elements in A. Each line i of the N subsequent lines (where 0 <= i <= N) contains an integer describing A[i].

// Constraints

// 1<= N <= 10^5

// 1 <= A[i] <= 10^5

// Sample Input 1

// 3

// 1

// 2

// 2

// Sample Output 1

// 0

// Explanation:

// Here N=3 A= [1,2,2]. 0 swaps are required here as the odd number is already on the left and all the even number are already on the right

 

// Sample Input 2

// 3

// 1

// 2

// 1

// Sample Output 2

// 1

// Explanation:

// Here N =3 A=[1,2,1]. We can swap 2 at 1st index with 1 at  0th index after which A becomes [2,1,1] satisfying the condition.

 

// Sample Input 3

// 6

// 1

// 2

// 3

// 4

// 5

// 6

// Sample Output 3

// 3

// Explanation:

// Here N =6 A= [1,2,3,4,5,6] We have to swap 4 one time to right and 2 two times to right making A = [1,3,5,2,4,6]

import java.util.Scanner;

public class SwapEvenOdd {
    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int arr[] = new int[n];
            for(int i = 0; i < n; i++){
                arr[i] = sc.nextInt();
            }
            int ans = 0;
            for(int i = 0; i < n; i++){
                for(int j = i; j < n - 1; j++){
                    if((arr[j] % 2 == 0) && (arr[j + 1] % 2 == 1)) {
                        swap(arr, j, j + 1);
                        ans++;
                        break;
                    }
                }
            }
            System.out.println(ans);
        }
    }
}
