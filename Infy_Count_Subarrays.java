/*
Problem Statement:
Given array arr of N integers and low and high (where low <= high)
Count number of contiguous subarrays where every element arr[i] satisfies the condition :
low <= arr[i] <= high

Input Format:
The first line contains a integer, N, denoting the size of the array.
Second line is low
Third line is high
Remaining lines are arr[0] to arr[N-1]

Test case 1:
Input :
3
1
2
1
2
3
Output :
6
explanation : The subarrays possible are {1,2,3,[1,2,3],[1,2],[2,3]}

Test case 2:
Input :
3
2
3
1
Output:
1

Test case 3:
Input : 
2
1
2
Output :
0

*/
import java.util.Scanner;

public class Infy_Count_Subarrays {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int low = sc.nextInt();
            int high = sc.nextInt();

            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            int count = 0;
            int i = 0;

            while (i < n) {

                // skip invalid elements
                if (arr[i] < low || arr[i] > high) {
                    i++;
                    continue;
                }

                // start of valid segment
                int j = i;
                while (j < n && arr[j] >= low && arr[j] <= high) {
                    j++;
                }

                int len = j - i;
                count += (len * (len + 1)) / 2;

                i = j; // move to next segment
            }

            System.out.println(count);
        }
    }
}