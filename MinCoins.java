
import java.util.Arrays;


// output : 3..Min coins required to get the target is 3 (3,3,1)
// You can take infinite amt of coins at arr[i]

public class MinCoins {
    public static int f(int arr[], int dp[][], int ind, int target) {
        if(ind == 0) {
            if(target % arr[0] == 0) {
                return target / arr[0];
            }
            else{
                return (int)1e9;
            }
        }
        if(dp[ind][target] != -1) return dp[ind][target];
        int notPick = 0 + f(arr, dp, ind - 1, target);
        int pick = (int)1e9;
        if(arr[ind] <= target) {
            pick = 1 + f(arr, dp, ind, target - arr[ind]);
        }

        return dp[ind][target] = Math.min(pick, notPick);
    }
    public static void main(String[] args) {
        int arr[] = { 1, 2, 3};
        int target = 7;
        int dp[][] = new int[arr.length][target + 1];
        for(int row[]: dp){
            Arrays.fill(row, -1);
        }
        int ans = f(arr, dp, arr.length - 1, target);
        System.out.println(ans);
    }
}
