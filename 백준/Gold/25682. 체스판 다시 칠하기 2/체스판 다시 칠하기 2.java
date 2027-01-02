import java.io.*;
import java.util.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    public static void main(String[] args) throws Exception {
        st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        Character[][] grid = new Character[N + 1][M + 1];

        for (int i = 0; i < N; i++) {
            String row = br.readLine();
            for (int j = 0; j < M; j++) {
                grid[i + 1][j + 1] = row.charAt(j);
            }
        }

        int[][] prefixBW = new int[N + 1][M + 1];

        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= M; j++) {

                // i + j가 짝수면 B, 홀수면 W가 되어야 함
                int isEven = ((i + j) % 2 == 0) ? 1 : 0;
                int isBlack = (grid[i][j] == 'B') ? 1 : 0;

                prefixBW[i][j] = 
                        prefixBW[i - 1][j] 
                        + prefixBW[i][j - 1] 
                        - prefixBW[i - 1][j - 1]
                        + ( 1 - (isEven ^ isBlack) );
            }
        }

        int[][] prefixWB = new int[N + 1][M + 1];

        for (int i = 1; i <= N; i++) {
            for (int j = 1; j <= M; j++) {

                // i + j가 짝수면 W, 홀수면 B가 되어야 함
                int isEven = ((i + j) % 2 == 0) ? 1 : 0;
                int isWhite = (grid[i][j] == 'W') ? 1 : 0;

                prefixWB[i][j] = 
                        prefixWB[i - 1][j] 
                        + prefixWB[i][j - 1] 
                        - prefixWB[i - 1][j - 1]
                        + ( 1 - (isEven ^ isWhite) );
            }
        }

        int min = 2000 * 2000;

        // (i, j) ~ (i + K - 1, j + K - 1)
        for (int i = 1; i <= N; i++) {
            if (i + K - 1 > N) break;
            for (int j = 1; j <= M; j++) {
                if (j + K - 1 > M) break;
                int cand1 = 
                    prefixBW[i + K - 1][j + K - 1]
                    - prefixBW[i - 1][j + K - 1]
                    - prefixBW[i + K - 1][j - 1]
                    + prefixBW[i - 1][j - 1];
                int cand2 = 
                    prefixWB[i + K - 1][j + K - 1]
                    - prefixWB[i - 1][j + K - 1]
                    - prefixWB[i + K - 1][j - 1]
                    + prefixWB[i - 1][j - 1];
                min = Math.min(min, cand1);
                min = Math.min(min, cand2);
            }
        }

        System.out.print(min);
    }
}