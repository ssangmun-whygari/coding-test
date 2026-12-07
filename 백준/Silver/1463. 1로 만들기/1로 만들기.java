import java.util.*;
import java.io.*;

public class Main {
  public void solution() throws Exception {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int N = Integer.parseInt(br.readLine());
    int[] dp = new int[N + 1]; // 1 ~ N
    Arrays.fill(dp, Integer.MIN_VALUE);
    dp[1] = 0;
    for (int i = 2; i < N + 1; i++) {
      int cand1 = dp[i - 1] + 1;
      int cand2 = Integer.MIN_VALUE;
      int cand3 = Integer.MIN_VALUE;
      if (i % 3 == 0) {
        cand2 = dp[i / 3] + 1;
      }
      if (i % 2 == 0) {
        cand3 = dp[i / 2] + 1;
      }
      if (cand1 < 0) cand1 = Integer.MAX_VALUE;
      if (cand2 < 0) cand2 = Integer.MAX_VALUE;
      if (cand3 < 0) cand3 = Integer.MAX_VALUE;

      dp[i] = Math.min(Math.min(cand1, cand2), cand3);
    }
    System.out.println(dp[N]);
  }
  
  public static void main(String[] args) throws Exception {
    new Main().solution();
  }
}