import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());
        int[] arr = new int[N];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int[] dp = new int[N];
        dp[0] = arr[0];

        for (int i = 1; i < N; i++) {
            // 연속된 수를 끌고 올까? 아니면 새로 시작하는 게 나을까?

            // dp[i - 1] + arr[i], arr[i]
            dp[i] = Math.max(dp[i - 1] + arr[i], arr[i]);
        }

        System.out.print(Arrays.stream(dp).max().orElse(0));
    }
}