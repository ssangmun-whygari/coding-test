import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        int[] dp = new int[N + 1];
        int[] trace = new int[N + 1];

        Arrays.fill(dp, 1_000_000);
        dp[1] = 0;

        for (int i = 1; i <= N; i++) {
            // dp[i] + 1, dp[i] * 2, dp[i] * 3
            if (i + 1 <= N && dp[i] + 1 < dp[i + 1]) {
                dp[i + 1] = dp[i] + 1;
                trace[i + 1] = i;
            }
            if (i * 2 <= N && dp[i] + 1 < dp[i * 2]) {
                dp[i * 2] = dp[i] + 1;
                trace[i * 2] = i;
            }
            if (i * 3 <= N && dp[i] + 1 < dp[i * 3]) {
                dp[i * 3] = dp[i] + 1;
                trace[i * 3] = i;
            }
        }

        List<Integer> list = new ArrayList<>();
        list.add(N);

        int x = N;
        while (x != 1) {
            x = trace[x];
            list.add(x);
        }

        // System.out.println(list);

        StringBuilder sb = new StringBuilder();
        sb.append(dp[N]);
        sb.append("\n");
        for (int el : list) {
            sb.append(el);
            sb.append(" ");
        }
        System.out.println(sb.toString());
    }
}