public class PrimeNumbers {
    public static void main(String[] args) {

        for (int n = 2; n <= 50; n++) {

            if (n == 40)
                break;

            if (n % 2 == 0)
                continue;

            boolean prime = true;

            for (int i = 2; i < n; i++) {
                if (n % i == 0) {
                    prime = false;
                    break;
                }
            }

            if (prime)
                System.out.println(n);
        }
    }
}