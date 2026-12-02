class DSU {
    int parent[];
    int rank[];

    DSU (int n) {
        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            rank[i] = 0;
        }
    }

    int find (int x) {
        if (x != parent[x]) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    void union (int x, int y) {
        int px = find(x);
        int py = find(y);

        if (px == py) return;

        if (rank[px] > rank[py]) {
            parent[py] = px;
        }
        else if (rank[px] < rank[py]) {
            parent[px] = py;
        }
        else {
            parent[px] = py;
            rank[py]++;
        }
    }
}
class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        DSU dsu = new DSU(n);

        for (List<Integer> p : pairs) {
            dsu.union (p.get(0), p.get(1));
        }

        Map<Integer, List<Character>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = dsu.find(i);

            map.putIfAbsent(root, new ArrayList<>());
            map.get(root).add(s.charAt(i));
        }

        for (List<Character> list : map.values()) {
            Collections.sort(list);
        }

        Map<Integer, Integer> index = new HashMap<>();
        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int root = dsu.find(i);
            int idx = index.getOrDefault(root, 0);
            ans.append(map.get(root).get(idx));
            index.put(root, idx + 1);
        }

        return ans.toString();
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna