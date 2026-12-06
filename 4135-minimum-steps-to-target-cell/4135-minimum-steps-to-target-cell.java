class Solution {
    public int minStepsToTarget(int[][] grid, int[] target) {
        int n = grid.length;
        int m = grid[0].length;

        Queue<int[]> q = new ArrayDeque<>();
        boolean visited[][] = new boolean[n][m];
        for (int i = 0; i < n; i++) {
            if ((grid[i][0] & 8) != 0 && !visited[i][0]) {
                q.add(new int[] {i, 0, 1});
                visited[i][0] = true;
            }
            if ((grid[i][m - 1] & 2) != 0 && !visited[i][m - 1]) {
                q.add(new int[] {i, m - 1, 1});
                visited[i][m - 1] = true;
            }
        }

        for (int i = 0; i < m; i++) {
            if ((grid[0][i] & 1) != 0 && !visited[0][i]) {
                q.add(new int[] {0, i, 1});
                visited[0][i] = true;
            }
            if ((grid[n - 1][i] & 4) != 0 && !visited[n - 1][i]) {
                q.add(new int[] {n - 1, i, 1});
                visited[n - 1][i] = true;
            }
        }

        int dr[] = {0, -1, 0, 1};
        int dc[] = {1, 0, -1, 0};
        int dir[] = {2, 1, 8, 4};
        while (!q.isEmpty()) {
            int curr[] = q.poll();

            int row = curr[0];
            int col = curr[1];
            int dist = curr[2];

            if (row == target[0] && col == target[1]) return dist;

            for (int i = 0; i < 4; i++) {
                int r = row + dr[i];
                int c = col + dc[i];

                if (r < 0 || c < 0 || r >= n || c >= m || visited[r][c] || (grid[row][col] & dir[i]) == 0) continue;

                q.add(new int[] {r, c, dist + 1});
                visited[r][c] = true;
            }
            
        }

        return -1;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna