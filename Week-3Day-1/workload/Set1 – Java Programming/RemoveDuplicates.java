
public class RemoveDuplicates {
    public static void main(String[] args) {

        int[] arr = { 1, 2, 2, 3, 4, 4, 5 };

        int n = arr.length;
        int index = 0;

        for (int i = 0; i < n; i++) {

            boolean duplicate = false;

            for (int j = 0; j < index; j++) {

                if (arr[i] == arr[j]) {
                    duplicate = true;
                    break;
                }
            }

            if (!duplicate) {
                arr[index] = arr[i];
                index++;
            }
        }

        for (int i = 0; i < index; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
