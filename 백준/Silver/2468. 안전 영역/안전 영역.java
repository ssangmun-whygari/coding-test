import java.util.*;
import java.io.*;

public class Main {
    public static int[][] grid;
    public static int N;
    public static boolean[][] visited;

    public static int[] dx = new int[] {0, 1, 0, -1};
    public static int[] dy = new int[] {1, 0, -1, 0};

    public static int areaNum = 0;
    public static int ans = 0;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());

        grid = new int[N][N];
        visited = new boolean[N][N];

        StringTokenizer st;
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < N; j++) {
                int x = Integer.parseInt(st.nextToken());
                grid[i][j] = x;
            }
        }

        for (int i = 0; i <= 100; i++) {
            process(i);
        }

        System.out.println(ans);
    }

    public static void process(int rain) {
        // visited 초기화
        for (int i = 0; i < N; i++) {
            Arrays.fill(visited[i], false);
        }

        // rain 이하를 다 물에 잠기게 함
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (grid[i][j] <= rain) visited[i][j] = true;
            }
        }

        // 안전한 영역의 개수 세기
        areaNum = 0;
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (visited[i][j] == false) {
                    areaNum++;
                    dfs(i, j);
                }
            }
        }
        ans = Math.max(ans, areaNum);

        // System.out.println("rain : " + rain + ", areaNum : " + areaNum);
    }

    public static void dfs(int x, int y) {
        for (int i = 0; i < 4; i++) {
            int nextX = x + dx[i];
            int nextY = y + dy[i];

            if (inRange(nextX, nextY) && visited[nextX][nextY] == false) {
                visited[nextX][nextY] = true;
                dfs(nextX, nextY);
            }
        }
    }

    public static boolean inRange(int x, int y) {
        return x >= 0 && x < N && y >= 0 && y < N;
    }
}