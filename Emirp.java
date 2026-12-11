class Emirp {
    public static void main(String[] args) {
        int i, j;

        for (i = 2; i <= 100; i++) {

            int c = 0;
            for (j = 1; j <= i; j++) {
                if (i % j == 0)
                    c++;
            }

            int t = i;
            int rev = 0;

            while (t != 0) {
                int rem = t % 10;
                rev = rev * 10 + rem;
                t = t / 10;
            }

            int cnt = 0;
            for (int k = 1; k <= rev; k++) {
                if (rev % k == 0)
                    cnt++;
            }

            if (c == 2 && cnt == 2 && rev != i)
                System.out.println(i);
        }
    }
}