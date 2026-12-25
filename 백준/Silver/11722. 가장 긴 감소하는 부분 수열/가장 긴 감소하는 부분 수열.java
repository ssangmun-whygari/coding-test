import java.io.*;
import java.util.*;

public class Main {

    public static int MAX_NUM = 1000;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int N = Integer.parseInt(br.readLine());
        int[] arr = new int[N + 1];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 1; i <= N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        // dp[x][y] : y번째 숫자까지 고려했을 때 마지막으로 고른 숫자가 x인 부분 수열의 길이
        int[][] dp = new int[MAX_NUM + 1][N + 1];

        for (int i = 1; i <= MAX_NUM; i++) {
            for (int j = 1; j <= N; j++) {
                dp[i][j] = -10000;
            }
        }

        for (int i = 1; i <= N; i++) {
            dp[arr[i]][i] = 1;
        }

        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= MAX_NUM; j++) {
                // i번쨰 숫자 차례에서 선택을 안한다면
                dp[j][i] = Math.max(dp[j][i], dp[j][i - 1]);

                // i번쨰 숫자를 고른다면
                if (j > arr[i]) {
                    dp[arr[i]][i] = Math.max(dp[arr[i]][i], dp[j][i - 1] + 1);
                }
            }
        }

        int ans = 0;
        for (int i = 1; i <= MAX_NUM; i++) {
            ans = Math.max(ans, dp[i][N]);
        }
        System.out.print(ans);
    }
}