class Solution {
    public int countValidStrings(int n, int k) {
      
        long mod = 1000000007;
        long s = 1;
        for (int i = 0; i < n; i++) {
            if (i < k)
                s = (s * 26) % mod;
            else
                s = (s * 25) % mod;
        }
        return (int) s;
    }
}