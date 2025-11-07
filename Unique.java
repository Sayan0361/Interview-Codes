import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

// n = 10
// arr[] = [1,4,1,3,2,1,1,5,3,3]
// output : [2,4,5]

public class Unique {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){
            System.out.print("n = ");
            int n = sc.nextInt();
            int arr[] = new int[n];
            
            System.out.print("\nArray Elements = ");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            ArrayList<Integer> ans = new ArrayList<>();
            Map<Integer,Integer> map = new HashMap<>();
            // find frequency
            for(Integer num:arr){
                if(map.containsKey(num)){
                    map.put(num,map.get(num)+1);
                }
                else{
                    map.put(num, 1);
                }
            }
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                Integer key = entry.getKey();
                Integer value = entry.getValue();

                if(value == 1) ans.add(key);
            }
            System.out.println("Unique elements are ");
            for(Integer ele:ans) System.out.print(ele + " ");
        }
    }
}
