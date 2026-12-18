import java.util.*;
import java.io.*;

public class Main {
    public static int[][] grid;
    public static int N;
    public static Set<Integer> set = new HashSet<>();
    public static int[] cnts = new int[3];
    public static int OFFSET = 1;


    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        N = Integer.parseInt(br.readLine());
        StringTokenizer st;
        grid = new int[N][N];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < N; j++) {
                int cell = Integer.parseInt(st.nextToken());
                grid[i][j] = cell;
            }
        }

        // System.out.print(grid(grid));

        recur(N, 0, 0);

        // System.out.println("cnts : " + Arrays.toString(cnts));

        System.out.println(cnts[0]);
        System.out.println(cnts[1]);
        System.out.println(cnts[2]);

    }

    public static void recur(int width, int sx, int sy) {
        if (width == 0) return;

        set.clear();
        int lastNum = 42;
        for (int i = sx; i < sx + width; i++) {
            for (int j = sy; j < sy + width; j++) {
                set.add(grid[i][j]);
                lastNum = grid[i][j];
                if (set.size() > 1) break;
            }
            if (set.size() > 1) break;
        }

        if (set.size() == 1) {
            cnts[lastNum + OFFSET] += 1;
            return;
        }

        int newWidth = width / 3;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                // (sx, sy), (sx + (width / 3) * 1)...
                // 일반화하면 (sx + (width / 3) * i, sy + (width / 3) * j)
                recur(newWidth, sx + (width / 3) * i, sy + (width / 3) * j);
            }
        }
    }

    public static String grid(int[][] grid) {
        StringBuilder sb = new StringBuilder();
        sb.append("[\n");
        for (int i = 0; i < N; i++) {
            sb.append("    ");
            for (int j = 0; j < N; j++) {
                // sb.append(grid[i][j] + " ");
                sb.append(String.format("%3s", grid[i][j]));
            }
            sb.append("\n");
        }
        sb.append("]\n");
        return sb.toString();
    }

}