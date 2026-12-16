class Solution {
    public int garbageCollection(String[] garbage, int[] travel) {
        int metal = 0, glass = 0, paper = 0, m = 0, g = 0, p = 0, ans = 0;
        int n = garbage.length;
        for (int i = 0; i < n; i++) {
            String s = garbage[i];
            int m1 = 0, g1 = 0, p1 = 0;
            int length = s.length();
            for (int k = 0; k < length; k++) {
                if (s.charAt(k) == 'M') {
                    m1++;
                } else if (s.charAt(k) == 'P') {
                    p1++;
                } else
                    g1++;
            }
            ans += m1;
            ans += g1;
            ans += p1;
            if (m1 != 0) {
                ans += m;
                m = 0;
            }
            if (g1 != 0) {
                ans += g;
                g = 0;
            }
            if (p1 != 0) {
                ans += p;
                p = 0;
            }
            if (i != n - 1) {
                p += travel[i];
                m += travel[i];
                g += travel[i];
            }

        }

        return ans;
    }
}