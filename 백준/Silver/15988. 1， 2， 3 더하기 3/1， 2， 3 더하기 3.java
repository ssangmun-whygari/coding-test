import java.io.*;

public class Main {
    public static int R = 1_000_000_009;
    public static int MAX_N = 1_000_000;
    public static StringBuilder sb = new StringBuilder();
    public static int[] dp = new int[MAX_N + 1];

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        // dp 테이블 만들기
        do_dp(MAX_N);


        int tc = Integer.parseInt(br.readLine());
        while (tc-- > 0) {
            int n = Integer.parseInt(br.readLine());
            sb.append(dp[n] + "\n");
        }

        System.out.print(sb);
    }

    public static void do_dp(int n) {
        dp[0] = 1;
        dp[1] = 1; // {1}
        for (int i = 2; i <= n; i++) {
            if (i == 2) {
                dp[2] = 2;
            } else {
                dp[i] = (dp[i] + dp[i - 1]) % R; // dp[i - 1] {...} + {1}
                dp[i] = (dp[i] + dp[i - 2]) % R; // dp[i - 2] {...} + {2}
                dp[i] = (dp[i] + dp[i - 3]) % R;
            }
        }
    }
}