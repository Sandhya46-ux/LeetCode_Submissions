class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        Queue<int[]> q = new ArrayDeque<>();
        boolean[][] vis = new boolean[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 2) {
                    q.add(new int[]{i, j, 0});
                    vis[i][j] = true;
                }
            }
        }

        int ans = 0;

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int i = curr[0];
            int j = curr[1];
            int time = curr[2];

            ans = Math.max(ans, time);

            if (i - 1 >= 0 && !vis[i - 1][j] && grid[i - 1][j] == 1) {
                q.add(new int[]{i - 1, j, time + 1});
                vis[i - 1][j] = true;
            }

            if (j + 1 < m && !vis[i][j + 1] && grid[i][j + 1] == 1) {
                q.add(new int[]{i, j + 1, time + 1});
                vis[i][j + 1] = true;
            }

            if (i + 1 < n && !vis[i + 1][j] && grid[i + 1][j] == 1) {
                q.add(new int[]{i + 1, j, time + 1});
                vis[i + 1][j] = true;
            }

            if (j - 1 >= 0 && !vis[i][j - 1] && grid[i][j - 1] == 1) {
                q.add(new int[]{i, j - 1, time + 1});
                vis[i][j - 1] = true;
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 1 && !vis[i][j]) {
                    return -1;
                }
            }
        }

        return ans;
    }
}










// class Solution {
//     public int orangesRotting(int[][] grid) {
//         int m = grid.length;
//         int n = grid[0].length;

//         Queue<int[]> q = new ArrayDeque<>();
//         int fresh = 0;
//         for (int r = 0; r < m; r++) {
//             for (int c = 0; c < n; c++) {
//                 if (grid[r][c] == 2) {
//                     q.add(new int[]{r, c});
//                 } else if (grid[r][c] == 1) {
//                     fresh++;
//                 }
//             }
//         }
//         if (fresh == 0) return 0;

//         int minutes = 0;
//         int[][] dirs = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
//         while (!q.isEmpty() && fresh > 0) {
//             int size = q.size();

//             for (int i = 0; i < size; i++) {
//                 int[] curr = q.poll();
//                 int r = curr[0], c = curr[1];

//                 for (int[] d : dirs) {
//                     int nr = r + d[0];
//                     int nc = c + d[1];

//                     if (nr >= 0 && nr < m && nc >= 0 && nc < n && grid[nr][nc] == 1) {
//                         grid[nr][nc] = 2;
//                         fresh--;
//                         q.add(new int[]{nr, nc});
//                     }
//                 }
//             }
//             minutes++;
//         }
//         return fresh == 0 ? minutes : -1;
//     }
// }