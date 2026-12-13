
import java.util.*;

public class GroupAnagrams {

    public static void main(String[] args) {

        String[] arr = {
                "eat", "tea", "tan", "ate", "nat", "bat"
        };

        HashMap<String, ArrayList<String>> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {

            // Convert string into character array
            char[] ch = arr[i].toCharArray();

            // Sort characters
            Arrays.sort(ch);

            // Create sorted string
            String key = new String(ch);

            // Check whether key exists
            if (!map.containsKey(key)) {

                map.put(key, new ArrayList<>());
            }

            // Add original word to its group
            map.get(key).add(arr[i]);
        }

        // Print groups
        System.out.println(map.values());
    }
}
