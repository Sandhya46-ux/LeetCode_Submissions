// import java.util.Arrays;
// class Solution {
//     public int deleteAndEarn(int[] nums) {
//         int maxVal = 0;
//         for (int num : nums) {
//             maxVal = Math.max(maxVal, num);
//         }
        
//         int[] points = new int[maxVal + 1];
//         for (int num : nums) {
//             points[num] += num;
//         }
//         return earn(maxVal, points);
//     }
    
//     private int earn(int num, int[] points) {
//         if (num <= 0) {
//             return 0;
//         }
//         int skip = earn(num - 1, points);
        
//         int take = points[num] + earn(num - 2, points);
//         return Math.max(skip, take);
//     }
// }


class Solution {
    public int deleteAndEarn(int[] nums) {
        int max=0;
        for(int x:nums)  max = Math.max(max,x);
        int[] freq = new int[max+1];
        for(int x:nums)
            freq[x]++;
        Integer[] dp = new Integer[max+1];
        return f(freq,1,dp);
    }

    private int f(int[] freq , int i, Integer[] dp){
        if(i>=freq.length){
            return 0;
        }
        if(dp[i]!=null){
            return dp[i];
        }
        int pick = freq[i]*i + f(freq,i+2,dp);
        int notPick = f(freq,i+1,dp);

        return dp[i] = Math.max(pick,notPick);
    }
}
