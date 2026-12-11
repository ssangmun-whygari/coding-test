import java.io.*;
import java.util.*;

public class Main {
    public static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    public static StringTokenizer st;
    public static StringBuilder sb = new StringBuilder();

    public static int N;
    public static int M;

    public static int SIZE = 8;

    public static void main(String[] args) throws IOException {
        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());

        char[][] grid = new char[N][M];

        for (int i = 0; i < N; i++) {
            String row = br.readLine();
            for (int j = 0; j < M ; j++) {
                char ch = row.charAt(j);
                grid[i][j] = ch;
            }
        }

        int ans = Integer.MAX_VALUE;
        for (int i = 0; i <= N - SIZE; i++) {
            for (int j = 0; j <= M - SIZE; j++) {
                ans = Math.min(ans, process(i, j, grid));
            }
        }

        System.out.print(ans);
    }

    public static int process(int sr, int sc, char[][] grid) {
        int cnt1 = 0;
        for (int i = sr; i < sr + SIZE; i++) {
            for (int j = sc; j < sc + SIZE; j++) {
                if ( (i + j) % 2 == 0 ) { // 'B'가 나타나야 한다고 가정
                    if (grid[i][j] == 'W') {
                        cnt1++;
                    }
                } else { // 'W'가 나타나야 한다고 가정
                    if (grid[i][j] == 'B') {
                        cnt1++;
                    }
                }
            }
        }

        int cnt2 = 0;
        for (int i = sr; i < sr + SIZE; i++) {
            for (int j = sc; j < sc + SIZE; j++) {
                if ( (i + j) % 2 == 0 ) { // 'W'가 나타나야 한다고 가정
                    if (grid[i][j] == 'B') {
                        cnt2++;
                    }
                } else { // 'B'가 나타나야 한다고 가정
                    if (grid[i][j] == 'W') {
                        cnt2++;
                    }
                }
            }
        }

        return Math.min(cnt1, cnt2);
    }
}