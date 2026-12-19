import java.io.*;
import java.util.*;

public class Main {
    public static int MAX_NUM = 1000;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int N = Integer.parseInt(br.readLine());
        int[] arr = new int[N];

        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        // dp[x][y] : 마지막으로 선택한 숫자가 x이고 y번째 인덱스의 숫자까지 고려했을 때 부분 수열 합의 최대값
        int[][] dp = new int[MAX_NUM + 1][N];
        for (int i = 0; i < dp.length; i++) {
            for (int j = 0; j < dp[0].length; j++) {
                dp[i][j] = -1;
            }
        }

        for (int i = 0; i < N; i++) {
            dp[0][i] = 0;
        }
        dp[arr[0]][0] = arr[0];

        for (int i = 1; i < N; i++) {
            for (int j = 0; j <= MAX_NUM; j++) {
                // dp[j][i - 1] : 전까지 고른 수 중에 j가 가장 큰 수였음 (j == 0은 아직 아무것도 안고른 경우)
                if (dp[j][i - 1] > -1) {
                    if (arr[i] > j) { // arr[i]를 마지막 수로 고르기로 결정할 수 있다.
                        dp[arr[i]][i] = Math.max(dp[j][i - 1] + arr[i], dp[arr[i]][i]);
                    }
                    dp[j][i] = Math.max(dp[j][i - 1], dp[j][i]); // arr[i]를 고르지 않을 수 있다.
                }

            }
        }

        int ans = 0;
        for (int i = 0; i <= MAX_NUM; i++) {
            ans = Math.max(dp[i][N - 1], ans);
        }
        System.out.println(ans);
    }
}