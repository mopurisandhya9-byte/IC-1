
import java.util.*;

public class WordBreak {
    public static void main(String[] args) {

        String s = "leetcode";

        String[] words = { "leet", "code" };

        HashSet<String> set = new HashSet<>();

        for (String word : words) {
            set.add(word);
        }

        int n = s.length();

        boolean[] dp = new boolean[n + 1];

        dp[0] = true;

        for (int i = 1; i <= n; i++) {

            for (int j = 0; j < i; j++) {

                if (dp[j] && set.contains(s.substring(j, i))) {

                    dp[i] = true;
                    break;

                }
            }
        }

        System.out.println(dp[n]);
    }
}
