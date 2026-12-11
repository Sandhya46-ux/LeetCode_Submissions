import java.util.*;
class Solution {
    //recursion
    // public int tribonacci(int n){
    //     if(n==0){
    //         return 0;
    //     }
    //     if(n<=2){
    //         return 1;
    //     }
    //     return tribonacci(n-1)+tribonacci(n-2)+tribonacci(n-3);
    // }



//Memoization
    // public int tribonacciMemo(int n, ArrayList<Integer>dp){
    //     if(n==0){
    //         return 0;
    //     }
    //     if(n<=2){
    //         return 1;
    //     }
    //     if (dp.get(n) != -1) {
    //         return dp.get(n);
    //     }
        
    //     int result = tribonacciMemo(n - 1, dp) + tribonacciMemo(n - 2, dp)+tribonacciMemo(n - 3, dp);
    //     dp.set(n, result);
    //     return result;
    // }
    // public int tribonacci(int n) {
    //     if(n==0) return 0;
    //     if(n<=2) return 1;
    //     ArrayList<Integer> dp = new ArrayList<>(Collections.nCopies(n + 1, -1));
    //     return tribonacciMemo(n, dp);
    // }


    
    //TABULATION
    public int tribonacci(int n){

        if (n == 0) return 0;
        if (n == 1 || n == 2) return 1;
        
        int[] dp = new int[n + 1];
        dp[0] = 0;
        dp[1] = 1;
        dp[2] = 1;
        
        for (int i = 3; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2] + dp[i - 3];
        }
        
        return dp[n];
    
    }

}