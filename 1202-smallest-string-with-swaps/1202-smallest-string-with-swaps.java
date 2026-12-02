import java.util.*;

class Solution {
    private static class DSU {
        int[] p;
        int[] r;

        DSU(int n) {
            p = new int[n];
            r = new int[n];
            for (int i = 0; i < n; i++) {
                p[i] = i;
            }
        }

        int find(int x) {
            if (p[x] != x) {
                p[x] = find(p[x]);
            }
            return p[x];
        }

        void union(int x, int y) {
            int px = find(x);
            int py = find(y);
            if (px != py) {
                if (r[px] < r[py]) {
                    p[px] = py;
                } else if (r[px] > r[py]) {
                    p[py] = px;
                } else {
                    p[py] = px;
                    r[px]++;
                }
            }
        }
    }

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        DSU dsu = new DSU(n);

        for (List<Integer> pair : pairs) {
            dsu.union(pair.get(0), pair.get(1));
        }

        Map<Integer, List<Integer>> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = dsu.find(i);
            map.computeIfAbsent(root, k -> new ArrayList<>()).add(i);
        }

        char[] res = new char[n];
        for (List<Integer> idx : map.values()) {
            int m = idx.size();
            char[] ch = new char[m];
            for (int i = 0; i < m; i++) {
                ch[i] = s.charAt(idx.get(i));
            }
            
            Arrays.sort(ch);
            
            for (int i = 0; i < m; i++) {
                res[idx.get(i)] = ch[i];
            }
        }

        return new String(res);
    }
}