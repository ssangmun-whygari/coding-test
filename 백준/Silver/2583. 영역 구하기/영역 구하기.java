import java.util.*;
import java.io.*;

public class Main {
    public static int M;
    public static int N;
    public static int[] dx = new int[] {0, 1, 0, -1};
    public static int[] dy = new int[] {1, 0, -1, 0};
    public static int DIR_NUM = 4;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        M = Integer.parseInt(st.nextToken());
        N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        boolean[][] grid = new boolean[M][N];

        for (int i = 0; i < K; i++) {
            st = new StringTokenizer(br.readLine());
            int __x1 = Integer.parseInt(st.nextToken());
            int __y1 = Integer.parseInt(st.nextToken());
            int __x2 = Integer.parseInt(st.nextToken());
            int __y2 = Integer.parseInt(st.nextToken());

            // (_x1, _y1) -> (_x1, M - _y1) -> (M - _y1, _x1)
            int _x1 = M - __y1;
            int _y1 = __x1;
            int _x2 = M - __y2;
            int _y2 = __x2;

            int x1 = _x2;
            int y1 = _y1;
            int x2 = _x1 - 1;
            int y2 = _y2 - 1;

            for (int j = x1; j <= x2; j++) {
                for (int k = y1; k <= y2; k++) {
                    grid[j][k] = true;
                }
            }
        }

        // System.out.println(str(grid));
        int cnt = 0;
        List<Integer> area = new ArrayList<>();
        for (int j = 0; j < M; j++) {
            for (int k = 0; k < N; k++) {
                if (grid[j][k] == false) {
                    grid[j][k] = true;
                    int cells = dfs(j, k, grid);
                    area.add(cells);
                    cnt++;
                }
            }
        }

        // System.out.println("cnt : " + cnt);
        // System.out.println("area : " + area);
        Collections.sort(area);

        StringBuilder sb = new StringBuilder();
        sb.append(cnt + "\n");
        for (int cells : area) {
            sb.append(cells + " ");
        }
        System.out.print(sb.toString());

    }

    public static int dfs(int x, int y, boolean[][] grid) {
        int result = 1;

        for (int i = 0; i < DIR_NUM; i++) {
            int nx = x + dx[i];
            int ny = y + dy[i];
            if (inRange(nx, ny) && grid[nx][ny] == false) {
                grid[nx][ny] = true;
                result += dfs(nx, ny, grid);
            }
        }

        return result;
    }

    public static boolean inRange(int x, int y) {
        return x >= 0 && x < M && y >= 0 && y < N;
    }


    public static String str(boolean[][] grid) {
        StringBuilder sb = new StringBuilder();
        sb.append("[\n");
        for (int i = 0; i < grid.length; i++) {
            sb.append("\t");
            for (int j = 0; j < grid[0].length; j++) {
                sb.append(grid[i][j] == true ? 'T' : 'F');
                sb.append(" ");
            }
            sb.append('\n');
        }
        sb.append("]\n");
        return sb.toString();
    }
}