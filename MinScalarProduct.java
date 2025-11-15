import java.util.*;

public class MinScalarProduct {
    public static int solve(int[] A, int[] B) {
        Arrays.sort(A);
        Arrays.sort(B);

        // reverse B for descending
        int n = B.length;
        for (int i = 0; i < n / 2; i++) {
            int temp = B[i];
            B[i] = B[n - 1 - i];
            B[n - 1 - i] = temp;
        }

        int sum = 0;
        for (int i = 0; i < A.length; i++) {
            sum += A[i] * B[i];
        }
        return sum;
    }

    public static void main(String[] args) {
        int[] A =  {1,4,3,2};
        int[] B =  {1,4,3,4};
        System.out.println(solve(A,B)); //25
    }
}
