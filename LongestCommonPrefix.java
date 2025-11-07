public class LongestCommonPrefix {
    public static void main(String[] args) {
        String strs[] = {"Flo ger", "Flo ght", "Flo gw","Flo g"};

        Solution sol = new Solution();
        String result = sol.longestCommonPrefix(strs);

        System.out.println("Longest Common Prefix: " + result);
    }
}

class Solution {
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0)
            return "";

        String pref = strs[0];
        int prefLen = pref.length();

        for (int i = 1; i < strs.length; i++) {
            String s = strs[i];
            while (prefLen > s.length() || !pref.substring(0, prefLen).equalsIgnoreCase(s.substring(0, prefLen))) {
                prefLen--;
                if (prefLen == 0)
                    return "";
                pref = pref.substring(0, prefLen);
            }
        }

        return pref.substring(0, prefLen);
    }
}
