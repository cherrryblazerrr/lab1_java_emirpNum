public class Main {
    public static void main(String[] args) {
        int n = 1000;
        int count = countEmirp(n);
        System.out.println("Кількість надпростих чисел до " + n + ": " + count);
    }

    static int countEmirp(int n) {
        boolean[] prime = eratosthenes(n);
        int count = 0;

        for (int i = 2; i <= n; i++) {
            if (prime[i]) {
                int reversed = reverseNumber(i);
                if (reversed != i && reversed <= n && prime[reversed]) {
                    count++;
                }
            }
        }
        return count;
    }


    static boolean[] eratosthenes(int n) {
        boolean[] prime = new boolean[n + 1];
        for (int i = 2; i <= n; i++) prime[i] = true;

        for (int i = 2; i * i <= n; i++) {
            if (prime[i]) {
                for (int j = i * i; j <= n; j += i) {
                    prime[j] = false;
                }
            }
        }
        return prime;
    }

    static int reverseNumber(int num) {
        int rev = 0;
        while (num > 0) {
            rev = rev * 10 + (num % 10);
            num /= 10;
        }
        return rev;
    }
}
