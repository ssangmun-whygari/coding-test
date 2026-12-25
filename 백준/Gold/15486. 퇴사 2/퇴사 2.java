import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static int MAX_N = 1_500_000;
    
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int N = Integer.parseInt(br.readLine());

        int[] dp = new int[MAX_N + 1 + 50]; // 1 ~ MAX_N + 50

        StringTokenizer st;
        for (int i = 1; i <= N; i++) {
            st = new StringTokenizer(br.readLine());
            int period = Integer.parseInt(st.nextToken());
            int price = Integer.parseInt(st.nextToken());

            dp[i] = Math.max(dp[i], dp[i - 1]);
            // start_day : i, end_day : start_day + period - 1
            // end_day + 1부터 상담 가능
            int day = i + period;
            dp[day] = Math.max(dp[day], dp[i] + price);
        }
        dp[N + 1] = Math.max(dp[N + 1], dp[N]);
        
        System.out.print(dp[N + 1]);
    }
}