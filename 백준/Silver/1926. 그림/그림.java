import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static int[][] grid;
    public static boolean[][] visited;

    public static int N;
    public static int M;

    public static int[] dx = new int[] {0, 1, 0, -1};
    public static int[] dy = new int[] {1, 0, -1, 0};

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        M = Integer.parseInt(st.nextToken());
        grid = new int[N][M];
        visited = new boolean[N][M];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());

            for (int j = 0; j < M; j++) {
                grid[i][j] = Integer.parseInt(st.nextToken());
                if (grid[i][j] == 0) {
                    visited[i][j] = true;
                }
            }
        }

        int cnt = 0;
        int maxArea = 0;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                if (visited[i][j] == false) {
                    visited[i][j] = true;
                    int area = dfs(i, j);
                    maxArea = Math.max(area, maxArea);
                    cnt++;
                }
            }
        }

        System.out.println(cnt);
        System.out.println(maxArea);
    }

    public static int dfs(int x, int y) {
        int area = 1;
        for (int i = 0; i < 4; i++) {
            int nx = x + dx[i];
            int ny = y + dy[i];

            if (inRange(nx, ny) && !visited[nx][ny]) {
                visited[nx][ny] = true;
                area += dfs(nx, ny);
            }
        }
        return area;
    }

    public static boolean inRange(int x, int y) {
        return x >= 0 && x < N && y >= 0 && y < M;
    }
}