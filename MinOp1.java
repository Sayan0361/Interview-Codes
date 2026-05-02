// Given: array arr
// Operation: you can increase any element by 1
// Goal: make arr strictly increasing
// Return: minimum operations

// Example
// [1, 1, 1] → ans = 3
// convert to 1,2,3

import java.util.Scanner;

public class MinOp1 {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){
            int n = sc.nextInt();
            int arr[] = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            int operations = 0;
            for (int i = 1; i < n; i++) {
                if(arr[i] <= arr[i - 1]) { // a[i] = 1, and a[i - 1] = 2
                    int needed = arr[i - 1] + 1; // needed = 2 + 1 = 3
                    operations += needed - arr[i]; // operations = 3 - 1 = 2
                    arr[i] = needed; // make that number = needed
                }
            }

            System.out.println(operations);
        }
    }
}
