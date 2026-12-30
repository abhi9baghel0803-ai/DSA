import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        long n = sc.nextLong();
        long k = sc.nextLong();

        long x = 1, high = n;

        while (x <= high) {
            long mid = x + (high - x) / 2;

            long sum = mid * (mid + 1) / 2;
            long candies = sum - (n - mid);

            if (candies == k) {
                System.out.println(n - mid);
                return;
            } else if (candies < k) {
                x = mid + 1;
            } else {
                high = mid - 1;
            }
        }
    }
}
