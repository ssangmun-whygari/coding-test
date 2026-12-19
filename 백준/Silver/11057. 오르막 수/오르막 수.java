import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        // dp[x][y] : x자리이면서 y로 끝나는 오르막 수의 개수
        int[][] dp = new int[N + 1][10];

        for (int i = 0; i <= 9; i++) {
            dp[1][i] = 1;
        }

        for (int x = 2; x <= N; x++) {
            // dp[x - 1][0] -> dp[x][0]
            // =========================
            // dp[x - 1][0] -> dp[x][1]
            // dp[x - 1][1] -> dp[x][1]
            // =========================
            for (int y0 = 0; y0 <= 9; y0++) {
                for (int y = 0; y <= y0; y++) {
                    dp[x][y0] += dp[x - 1][y];
                    dp[x][y0] %= 10007;
                }
            }
        }

        int ans = 0;
        for (int i = 0; i <= 9; i++) {
            ans += dp[N][i];
        }
        System.out.print(ans % 10007);
    }
}