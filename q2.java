package test;
import java.util.Scanner;
public class q2 {



    public class DeliveryDrone {
        public static long countRoutes(int n, boolean[] noFly) {
            // If the destination itself is a no-fly zone, return 0
            if (noFly[n]) {
                return 0;
            }

            long[] dp = new long[n + 1];
            dp[0] = 1;

            if (n >= 1) {
                dp[1] = noFly[1] ? 0 : 1;
            }
            if (n >= 2) {
                dp[2] = noFly[2] ? 0 : dp[0] + dp[1];
            }

            for (int i = 3; i <= n; i++) {
                if (noFly[i]) {
                    dp[i] = 0;
                    continue;
                }
                dp[i] = dp[i - 1] + dp[i - 2] + dp[i - 3];
            }

            return dp[n];
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            // Input: Total checkpoints (N)
            int n = sc.nextInt();

            // Input: Number of no-fly checkpoints
            int k = sc.nextInt();

            boolean[] noFly = new boolean[n + 1];
            for (int i = 0; i < k; i++) {
                int checkpoint = sc.nextInt();
                if (checkpoint >= 1 && checkpoint <= n) {
                    noFly[checkpoint] = true;
                }
            }

            System.out.println(countRoutes(n, noFly));
            sc.close();
        }
    }

}
