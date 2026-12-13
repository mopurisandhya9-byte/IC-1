
import java.util.HashSet;

public class LongestSubstring {
    public static void main(String[] args) {

        String s = "abcabcbb";

        HashSet<Character> set = new HashSet<>();

        int start = 0;
        int maxLength = 0;

        for (int end = 0; end < s.length(); end++) {

            char ch = s.charAt(end);

            while (set.contains(ch)) {

                set.remove(s.charAt(start));
                start++;
            }

            set.add(ch);

            int length = end - start + 1;

            maxLength = Math.max(maxLength, length);
        }

        System.out.println("Length: " + maxLength);
    }
}
