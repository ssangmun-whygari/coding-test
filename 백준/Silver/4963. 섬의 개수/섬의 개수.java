import java.util.*;
import java.io.*;

public class Main {
    public static int h;
    public static int w;
    public static int[] dx = { -1, 0, 1, 1 ,1,  0, -1, -1 };
    public static int[] dy = { 1, 1, 1, 0, -1, -1, -1,  0 };
    public static int DIR_NUM = 8;
    public static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int tc = 0;
        while (true) {
            tc++;
            st = new StringTokenizer(br.readLine());
            w = Integer.parseInt(st.nextToken());
            h = Integer.parseInt(st.nextToken());

            if (w == 0 && h == 0) break;

            boolean[][] visited = new boolean[h][w];
            boolean[][] lands = new boolean[h][w];

            int cnt = 0;
            for (int i = 0; i < h; i++) {
                st = new StringTokenizer(br.readLine());
                for (int j = 0; j < w; j++) {
                    int x = Integer.parseInt(st.nextToken());
                    lands[i][j] = (x == 1) ? true : false;
                    visited[i][j] = (x == 0) ? true : false;
                }
                
            }

            // System.out.print(grid(lands));

            cnt = countLandNum(visited, lands);
            sb.append(cnt);
            sb.append('\n');
        }

        System.out.print(sb.toString());
    }

    public static int countLandNum(boolean[][] visited, boolean[][] lands) {
        int cnt = 0;
        for (int i = 0; i < h; i++) {
            for (int j = 0; j < w; j++) {
                if (visited[i][j] == false) {
                    cnt++;
                    dfs(i, j, visited);
                }
            }
        }
        return cnt;
    }

    public static void dfs(int x, int y, boolean[][] visited) {
        for (int i = 0; i < DIR_NUM; i++) {
            int nextX = x + dx[i];
            int nextY = y + dy[i];

            if (inRange(nextX, nextY) && visited[nextX][nextY] == false) {
                visited[nextX][nextY] = true;
                dfs(nextX, nextY, visited);
            }
        }
    }

    public static boolean inRange(int x, int y) {
        return x >= 0 && x < h && y >= 0 && y < w;
    }

    public static String grid(boolean[][] grid) {
        StringBuilder sb = new StringBuilder();
        
        sb.append("[\n");
        for (int i = 0; i < grid.length; i++) {
            sb.append('\t');
            for (int j = 0; j < grid[0].length; j++) {
                sb.append((grid[i][j] == true) ? 'T' : 'F');
                sb.append(' ');
            }
            sb.append('\n');
        }
        sb.append("]\n");

        return sb.toString();
    }
}
