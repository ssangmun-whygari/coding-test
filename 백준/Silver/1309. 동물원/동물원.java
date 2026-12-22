import java.util.*;
import java.io.*;

public class Main {
    public static int OFFSET = 1;
    public static int X = 9901;

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();

        // dp[x][y] : x번쨰(0-based) 행을 대상으로
        // y = -1일때 두 열 모두 다 비었음
        // y = 0일때 첫번쨰 열이 채워짐
        // y = 1일때 두번쨰 열이 채워짐

        int[][] dp = new int[N][3];
        dp[0][-1 + OFFSET] = 1;
        dp[0][0 + OFFSET] = 1;
        dp[0][1 + OFFSET] = 1;

        for (int x = 1; x <= N - 1; x++) {
            dp[x][-1 + OFFSET] += (dp[x - 1][-1 + OFFSET] + dp[x - 1][0 + OFFSET] + dp[x - 1][1 + OFFSET]);
            dp[x][0 + OFFSET] += (dp[x - 1][-1 + OFFSET] + dp[x - 1][1 + OFFSET]);
            dp[x][1 + OFFSET] += (dp[x - 1][-1 + OFFSET] + dp[x - 1][0 + OFFSET]);

            dp[x][-1 + OFFSET] %= X;
            dp[x][0 + OFFSET] %= X;
            dp[x][1 + OFFSET] %= X;
        }

        int ans = (dp[N - 1][0] + dp[N - 1][1] + dp[N - 1][2]) % X;
        System.out.print(ans);
    }

}