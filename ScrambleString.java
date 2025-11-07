import java.util.HashMap;
import java.util.Map;

public class ScrambleString {
    static Map<String, Boolean> dp = new HashMap<>();

    public static boolean isScramble(String s1, String s2) {
        if (s1.equals(s2)) return true;
        if (s1.length() != s2.length()) return false;

        String key = s1 + "_" + s2;
        if (dp.containsKey(key)) return dp.get(key);

        int n = s1.length();
        int[] count = new int[26];
        for (int i = 0; i < n; i++) {
            count[s1.charAt(i) - 'a']++;
            count[s2.charAt(i) - 'a']--;
        }
        for (int c : count) if (c != 0) return dp.put(key, false);

        for (int i = 1; i < n; i++) {
            if ((isScramble(s1.substring(0, i), s2.substring(0, i)) &&
                 isScramble(s1.substring(i), s2.substring(i))) ||
                (isScramble(s1.substring(0, i), s2.substring(n - i)) &&
                 isScramble(s1.substring(i), s2.substring(0, n - i))))
                return dp.put(key, true);
        }

        return dp.put(key, false);
    }

    public static void main(String[] args) {
        System.out.println(isScramble("great", "rgeat")); // true
    }
}
