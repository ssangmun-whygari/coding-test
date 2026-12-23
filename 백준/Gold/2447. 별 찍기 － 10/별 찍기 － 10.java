import java.util.*;
import java.io.*;

public class Main {
    public static int N;
    public static boolean[][] grid;
    public static int[] dx = new int[] {-1, -1, -1, 0, 1, 1, 1, 0};
    public static int[] dy = new int[] {-1, 0, 1, 1, 1, 0, -1, -1};
    public static int DIR_NUM = 8;
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        N = sc.nextInt();

        grid = new boolean[N][N];

        recur(0, 0, N);

        printGrid();
    }

    public static void recur(int sx, int sy, int len) {
        if (len == 3) {
            int cx = sx + 1;
            int cy = sy + 1;
            for (int i = 0; i < DIR_NUM; i++) {
                grid[cx + dx[i]][cy + dy[i]] = true;
            }
            return;
        }

        int cx = sx + len / 3;
        int cy = sy + len / 3;
        for (int i = 0; i < DIR_NUM; i++) {
            int _sx = cx + dx[i] * (len / 3);
            int _sy = cy + dy[i] * (len / 3);
            recur(_sx, _sy, len / 3);
        }
    }

    public static void printGrid() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                sb.append(grid[i][j] == true ? "*" : " ");
            }
            sb.append("\n");
        }

        System.out.print(sb.toString());
    }
}