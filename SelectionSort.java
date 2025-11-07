
import java.util.Scanner;

public class SelectionSort {
    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){
            int n = sc.nextInt();
            int arr[] = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            for (int i = 0; i < n - 1; i++) {
                int minIndex = i;
                for (int j = i + 1; j < n; j++) {
                    if(arr[minIndex] > arr[j]){
                        minIndex = j;
                    }
                }
                swap(arr, minIndex, i);
            }

            for(int a: arr) {
                System.out.print(a + " ");
            }
        }
    }
}