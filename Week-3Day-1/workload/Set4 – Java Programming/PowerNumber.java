
public class PowerNumber {

    static int power(int x, int n) {

        // Base condition
        if (n == 0) {
            return 1;
        }

        // Recursive call
        int half = power(x, n / 2);

        // If n is even
        if (n % 2 == 0) {
            return half * half;
        }

        // If n is odd
        else {
            return x * half * half;
        }
    }

    public static void main(String[] args) {

        int x = 2;
        int n = 5;

        System.out.println(power(x, n));
    }
}
