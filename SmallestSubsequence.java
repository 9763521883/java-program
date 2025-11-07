import java.util.Stack;

public class SmallestSubsequence {
    public static String smallestSubsequence(String s) {
        int[] freq = new int[26];
        boolean[] visited = new boolean[26];
        for (char c : s.toCharArray()) freq[c - 'a']++;

        Stack<Character> st = new Stack<>();
        for (char c : s.toCharArray()) {
            freq[c - 'a']--;
            if (visited[c - 'a']) continue;

            while (!st.isEmpty() && st.peek() > c && freq[st.peek() - 'a'] > 0)
                visited[st.pop() - 'a'] = false;

            st.push(c);
            visited[c - 'a'] = true;
        }

        StringBuilder res = new StringBuilder();
        for (char c : st) res.append(c);
        return res.toString();
    }

    public static void main(String[] args) {
        System.out.println(smallestSubsequence("cbacdcbc")); // Output: acdb
    }
}
