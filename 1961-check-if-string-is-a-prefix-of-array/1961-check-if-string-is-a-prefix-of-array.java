class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int idx = 0;
        int n = s.length();

        for (String word : words) {
            for (int i = 0; i < word.length(); i++) {
                if (idx == n || s.charAt(idx) != word.charAt(i)) {
                    return false;
                }
                idx++;
            }
            if (idx == n) {
                return true;
            }
        }

        return false;
    }
}