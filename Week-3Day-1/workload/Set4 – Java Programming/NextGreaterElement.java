
import java.util.Stack;
import java.util.Arrays;

public class NextGreaterElement {

    public static void main(String[] args) {

        int[] arr = { 4, 5, 2, 25 };

        int n = arr.length;

        int[] result = new int[n];

        Stack<Integer> st = new Stack<>();

        // Traverse from right to left
        for (int i = n - 1; i >= 0; i--) {

            // Remove smaller or equal elements
            while (!st.isEmpty() && st.peek() <= arr[i]) {
                st.pop();
            }

            // Find next greater element
            if (st.isEmpty()) {
                result[i] = -1;
            } else {
                result[i] = st.peek();
            }

            // Push current element
            st.push(arr[i]);
        }

        System.out.println(Arrays.toString(result));
    }
}
