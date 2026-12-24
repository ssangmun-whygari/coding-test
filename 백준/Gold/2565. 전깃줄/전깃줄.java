import java.io.*;
import java.util.*;

class Pair implements Comparable<Pair> {
    public int x, y;
    
    Pair(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public int compareTo(Pair other) {
        return Integer.compare(this.x, other.x);
    }
}


public class Main {
    public static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    public static StringTokenizer st = null;

    public static void main(String[] args) throws Exception {
        int N = nextInt();

        Pair[] pairs = new Pair[N];
        for (int i = 0; i < N; i++) {
            pairs[i] = new Pair(nextInt(), nextInt());
        }
        Arrays.sort(pairs);

        // dp[x][y] : x로 끝나고 y번째 수(0-based)까지 봤을 때 증가하는 수열의 길이
        int[][] dp = new int[501][N];
        for (int i = 0; i < dp.length; i++) {
            Arrays.fill(dp[i], -1000);
        }
        Arrays.fill(dp[0], 0);

        for (int i = 0; i < N; i++) {
            if (i == 0) {
                dp[pairs[0].y][0] = 1;
            } else {
                for (int j = 0; j <= 500; j++) {
                    // dp[j][i - 1], dp[pairs[i].y][i]
                    if (pairs[i].y > j) {
                        dp[pairs[i].y][i] = Math.max(dp[pairs[i].y][i], dp[j][i - 1] + 1);
                    }
                    dp[j][i] = Math.max(dp[j][i], dp[j][i - 1]);
                }
            }
        }

        int maxLength = 0;
        for (int i = 0; i <= 500; i++) {
            maxLength = Math.max(maxLength, dp[i][N - 1]);
        }

        System.out.print(N - maxLength);
    }

    public static int nextInt() throws Exception {
        if (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return Integer.parseInt(st.nextToken());
    }
}