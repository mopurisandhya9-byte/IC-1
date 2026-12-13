
public class SubarraySum {
    public static void main(String[] args) {

        int[] arr = { 1, 2, 3, 7, 5 };
        int target = 12;

        int start = 0;
        int sum = 0;

        for (int end = 0; end < arr.length; end++) {

            sum = sum + arr[end];

            while (sum > target && start <= end) {
                sum = sum - arr[start];
                start++;
            }

            if (sum == target) {

                System.out.print("Subarray: ");

                for (int i = start; i <= end; i++) {
                    System.out.print(arr[i] + " ");
                }

                return;
            }
        }

        System.out.println("No subarray found");
    }
}
