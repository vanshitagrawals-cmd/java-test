package test;
import java.util.Scanner;

public class Q1 {
        public static int countWays(int n, boolean[] blocked) {
            if (blocked[n]) {
                return 0;
            }

            int[] dp = new int [n + 1];
            dp[0] = 1;
            dp[1] = blocked[1] ? 0 :1;

            for (int i = 2; i <= n; i++) {
                if (blocked[i]) {
                    dp[i] = 0;
                    continue;
                }
                dp[i] = dp[i - 1] + dp[i - 2];
            }

            return dp[n];
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            int n = sc.nextInt();
            int k = sc.nextInt();

            boolean[] blocked = new boolean[n + 1];
            for (int i = 0; i < k; i++) {
                int floor = sc.nextInt();
                if (floor >= 1 && floor <= n) {
                    blocked[floor] = true;
                }
            }

            System.out.println(countWays(n, blocked));
            sc.close();
        }
    }

