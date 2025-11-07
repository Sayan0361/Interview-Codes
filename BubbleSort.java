import java.util.Scanner;

public class BubbleSort {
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
                for(int j = 0; j < n - 1 - i; j++){
                    if(arr[j] > arr[j+1]){
                        swap(arr, j, j + 1);
                    }
                }
            }

            for(int a: arr) {
                System.out.print(a + " ");
            }
        }
    }
}
