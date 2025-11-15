import java.util.Scanner;

public class QuickSort {
    public static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static int partitionIndx(int arr[], int low, int high){
        int pivot = arr[low];
        int i = low, j = high;
        while(i < j){
            while(arr[i] <= pivot && i <= high - 1) {
                i++;
            }
            while(arr[j] > pivot && j >= low + 1) {
                j--;
            }
            if(i < j) swap(arr,i,j);
        }
        swap(arr, low, j);
        return j;
    }
    public static void qs(int arr[], int low, int high) {
        if(low < high) {
            int pivot = partitionIndx(arr, low, high);
            qs(arr, low, pivot - 1);
            qs(arr, pivot + 1, high);
        }
    }
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){
            int n = sc.nextInt();
            int arr[] = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            qs(arr, 0, n - 1);

            for(int a: arr) {
                System.out.print(a + " ");
            }
        }
    }
}
