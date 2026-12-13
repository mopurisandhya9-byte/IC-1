
public class PrimeNumbers {
    public static void main(String[] args) {

        int start = 10;
        int end = 30;

        for (int n = start; n <= end; n++) {

            boolean prime = true;

            if (n < 2) {
                prime = false;
            }

            for (int i = 2; i * i <= n; i++) {

                if (n % i == 0) {
                    prime = false;
                    break;
                }
            }

            if (prime) {
                System.out.print(n + " ");
            }
        }
    }
}
