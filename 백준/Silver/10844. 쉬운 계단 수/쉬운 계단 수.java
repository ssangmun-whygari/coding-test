import java.util.*;
import java.io.*;

public class Main {
    public static int M = 1_000_000_000;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        if (N == 1) {
            System.out.print(9);
            System.exit(0);
        }

        int[][] dp = new int[N + 1][10]; // 1 ~ N자리, 0 ~ 9로 끝남
        for (int i = 1; i <= 9; i++) {
            dp[1][i] = 1;
        }

        for (int i = 2; i <= N; i++) {

            for (int j = 0; j <= 9; j++) {
                if (j == 0) {
                    dp[i][0] = dp[i - 1][1];
                } else if (j == 9) {
                    dp[i][9] = dp[i - 1][8];
                } else {
                    if (i == 2 && j == 1) {
                        dp[i][j] = dp[i - 1][j + 1];
                    } else {
                        dp[i][j] = (dp[i - 1][j + 1] + dp[i - 1][j - 1]) % M;
                    }
                }
            }

        }

        int ans = 0;
        for (int i = 0; i <= 9; i++) {
            ans += dp[N][i];
            ans %= M;
        }

        System.out.print(ans % M);
    }
}