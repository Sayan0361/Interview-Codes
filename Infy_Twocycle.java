/*
Problem Statement:
You are given a permutation P of the integers from 1 to N.
A fixed point of a permutation is an index i such that P[i] = i
You are required to perform exactly one swap of two elements at different indices i and j.
Your goal is to choose the indices i and j such that the number of fixed points in the resulting permutation is maximized.
Find the maximum number of fixed points possible after performing exactly 1 swap

Input Format:
The first line contains a integer, N, denoting the size of the permutation.
Permutation array (1 element in each line)

Test case 1:
Input :
5
1
3
2
5
4
Output :
3
explanation : swap P[2] = 3 with P[3] = 2
so total fixed points = 3 (1,2,3)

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
public class Infy_Twocycle {
    private static  int countFixedPoints(int n , int p[]){
        int fixedPoints = 0;
        for (int i = 1; i <= n; i++) {
            if(i == p[i]) fixedPoints++;
        }
        return fixedPoints;
    }
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)) {
            // Input
            int n = sc.nextInt();
            int p[] = new int[n + 1];
            for (int i = 1; i <= n; i++) {
                p[i] = sc.nextInt();
            }

            // Solution
            int fixedPoints = countFixedPoints(n,p);
            boolean hasTwoCycle = false;
            for(int i = 1; i <= n; i++) {
                if(p[i] != i) {
                    int j = p[i];
                    if(j >= 1 && j <= n && p[j] == i){
                        hasTwoCycle = true; 
                        break;
                    }
                }
            }

            int result;
            if(hasTwoCycle) {
                result = fixedPoints + 2;
            }
            else if(fixedPoints < n) {
                result = fixedPoints + 1;
            }
            else { // all fixed points
                result = fixedPoints - 2;
            }

            System.out.println(result);
        }
    }
}