class Solution {
    public int[][] findFarmland(int[][] land) {
        int n = land.length;
        int m = land[0].length;

        boolean visited[][] = new boolean[n][m];
        List<List<Integer>> ans = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (land[i][j] == 1 && !visited[i][j]) {
                    List<Integer> temp = new ArrayList<>();

                    temp.addAll(Arrays.asList(i, j, i, j));
                    solve (i, j, land, visited, temp);

                    ans.add(temp);
                }
            }
        }

        int[][] arr = new int[ans.size()][4];

        for (int i = 0; i < ans.size(); i++) {
            for (int j = 0; j < 4; j++) {
                arr[i][j] = ans.get(i).get(j);
            }
        }

        return arr;
    }

    private void solve (int i, int j, int[][] land, boolean visited[][], List<Integer> temp) {
        if (i < 0 || j < 0 || i >= land.length || j >= land[0].length || land[i][j] == 0 || visited[i][j]) return;
        temp.set(2, Math.max(temp.get(2), i));
        temp.set(3, Math.max(temp.get(3), j));

        visited[i][j] = true;
        solve (i + 1, j, land, visited, temp);
        solve (i, j + 1, land, visited, temp);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna