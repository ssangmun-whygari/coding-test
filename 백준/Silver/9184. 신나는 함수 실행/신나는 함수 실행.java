import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static int[][][] memo = new int[21][21][21];
    public static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws Exception {
        int N = memo.length;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                for (int k = 0; k < N; k++) {
                    memo[i][j][k] = Integer.MIN_VALUE;
                }
            }
        }

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        while (true) { 
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());

            int r = recur(a, b, c);

            if (a == -1 && b == -1 && c == -1) {
                break;
            }

            sb.append(String.format("w(%d, %d, %d) = %d", a, b, c, r));
            sb.append("\n");
        }

        System.out.print(sb.toString());
    }

    public static void save(int a, int b, int c, int x) {
        if (a >= 0 && a <= 20 && b >= 0 && b <= 20 && c >= 0 && c <= 20) {
            memo[a][b][c] = x;
        }
    }

    public static int recur(int a, int b, int c) {
        if (a <= 0 || b <= 0 || c <= 0) {
            return 1;
        }

        if (a > 20 || b > 20 || c > 20) {
            return recur(20, 20, 20);
        }

        if (memo[a][b][c] > Integer.MIN_VALUE) {
            return memo[a][b][c];
        }

        if (a < b && b < c) {
            int r1 = recur(a, b, c - 1);
            int r2 = recur(a, b - 1, c - 1);
            int r3 = recur(a, b - 1, c);
            save(a, b, c - 1, r1);
            save(a, b - 1, c - 1, r2);
            save(a, b - 1, c, r3);

            int r = r1 + r2 - r3;
            save(a, b, c, r);
            return r;
        }

        int r1 = recur(a - 1, b, c);
        int r2 = recur(a - 1, b - 1, c);
        int r3 = recur(a - 1, b, c - 1);
        int r4 = recur(a - 1, b - 1, c - 1);
        save(a - 1, b, c, r1);
        save(a - 1, b - 1, c, r2);
        save(a - 1, b, c - 1, r3);
        save(a - 1, b - 1, c - 1, r4);

        int r = r1 + r2 + r3 - r4;
        save(a, b, c, r);

        return r;
    }
}
