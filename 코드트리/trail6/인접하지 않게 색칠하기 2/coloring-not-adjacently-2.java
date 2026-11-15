import java.util.*;
public class Main {
    public static int[][][] dp;
    public static List<Integer>[] edges;
    public static int[] a;
    public static int k;
    public static boolean[] visited;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        edges = new ArrayList[n + 1];
        for (int i = 1; i <= n ; i++) {
            edges[i] = new ArrayList<>();
        }
        for (int i = 0; i < n - 1; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            edges[u].add(v);
            edges[v].add(u);
        }
        
        a = new int[n + 1];
        for (int i = 1; i <= n; i++) {
            a[i] = sc.nextInt();
        }

        k = sc.nextInt();

        dp = new int[n + 1][2][k + 1];
        for (int i = 0; i <= n; i++) {
            for (int j = 0; j < 2; j++) {
                for (int x = 0; x <= k; x++) {
                    dp[i][j][x] = -1;
                }
            }
        }

        visited = new boolean[n + 1];
        visited[1] = true;

        dfs(1);

        int ans = 0;
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j <= k; j++) {
                ans = Math.max(ans, dp[1][i][j]);
            }
        }
        System.out.println(ans);
    }

    public static void dfs(int cur) {
        int childCnt = 0;
        int lc = -1, rc = -1;
        for (int next: edges[cur]) {
            if (visited[next]) continue;
            visited[next] = true;
            dfs(next);
            childCnt++;
            if (lc == -1) {
                lc = next;
            } else {
                rc = next;
            }
        }

        if (childCnt == 0) { // 리프 노드
            dp[cur][0][0] = 0;
            dp[cur][1][1] = a[cur];
        } else {
            
            for (int i = 0; i <= k; i++) {
                for (int x = 0; x <= i; x++) {
                    
                    if (dp[lc][0][x] != -1 && dp[rc][0][i - x] != -1) {
                        dp[cur][0][i] = Math.max(dp[cur][0][i], dp[lc][0][x] + dp[rc][0][i - x]);
                    }
                    if (dp[lc][1][x] != -1 && dp[rc][0][i - x] != -1) {
                        dp[cur][0][i] = Math.max(dp[cur][0][i], dp[lc][1][x] + dp[rc][0][i - x]);
                    }
                    if (dp[lc][0][x] != -1 && dp[rc][1][i - x] != -1) {
                        dp[cur][0][i] = Math.max(dp[cur][0][i], dp[lc][0][x] + dp[rc][1][i - x]);
                    }
                    if (dp[lc][1][x] != -1 && dp[rc][1][i - x] != -1) {
                        dp[cur][0][i] = Math.max(dp[cur][0][i], dp[lc][1][x] + dp[rc][1][i - x]);
                    }

                }
            }

            for (int i = 0; i <= k - 1; i++) {
                for (int x = 0; x <= i; x++) {
                    if (dp[lc][0][x] == -1 || dp[rc][0][i - x] == -1) continue;
                    dp[cur][1][i + 1] = Math.max(dp[cur][1][i + 1], dp[lc][0][x] + dp[rc][0][i - x] + a[cur]);
                }
            }

        } // if-else end

    }
}