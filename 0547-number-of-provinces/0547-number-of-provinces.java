class Solution {
    public void dfs(int node, int[][] con, int[] vis) {
        vis[node] = 1;
        for (int j = 0; j <con.length; j++) {

            if (con[node][j] == 1 && vis[j] == 0) {
                dfs(j,con, vis);
            }
        }
    }
    public int findCircleNum(int[][] con) {
        int n = con.length;
        int[] vis = new int[n];

        int count = 0;
        for (int i = 0; i < n; i++) {

            if (vis[i] == 0) {
                count++;
                dfs(i,con, vis);
            }
        }
        return count;
    }
}
