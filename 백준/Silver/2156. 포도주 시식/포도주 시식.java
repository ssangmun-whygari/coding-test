import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(br.readLine());
        }

        int[][] dp = new int[n][3]; // 0, 1, 2
        for (int i = 0; i < n; i++) {
            Arrays.fill(dp[i], -1);
        }

        dp[0][0] = 0;
        dp[0][1] = arr[0];
        for (int i = 1; i < n; i++) {
            if (dp[i - 1][0] > -1) {
                dp[i][1] = Math.max(dp[i][1], dp[i - 1][0] + arr[i]);
                dp[i][0] = Math.max(dp[i][0], dp[i - 1][0]);
            }
            if (dp[i - 1][1] > -1) {
                dp[i][2] = Math.max(dp[i][2], dp[i - 1][1] + arr[i]);
                dp[i][0] = Math.max(dp[i][0], dp[i - 1][1]);
            }
            if (dp[i - 1][2] > -1) {
                dp[i][0] = Math.max(dp[i][0], dp[i - 1][2]);
            }
        }

        int max = Integer.MIN_VALUE;
        for (int i = 0; i <= 2; i++) {
            max = Math.max(max, dp[n - 1][i]);
        }
        System.out.print(max);

    }
}
