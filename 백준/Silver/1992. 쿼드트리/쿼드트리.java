import java.util.*;
import java.io.*;

public class Main {

    public static StringBuilder sb = new StringBuilder();

    public static int[][] grid;

    public void solution() throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        grid = new int[n][n];
        for (int i = 0; i < n; i++) {
            String str = br.readLine();
            for (int j = 0; j < n; j++) {
                grid[i][j] = str.charAt(j) - '0';
            }
        }

        recur(0, 0, n);

        System.out.print(sb.toString());
    }

    public void recur(int x, int y, int m) {
        boolean is_all_0 = true;
        boolean is_all_1 = true;

        for (int i = x; i < x + m; i++) {
            for (int j = y; j < y + m; j++) {
                if (grid[i][j] == 1) {
                    is_all_0 = false;
                } else {
                    is_all_1 = false;
                }
            }
        }
        
        if (is_all_0 == true) {
            sb.append("0");
        } else if (is_all_1 == true) {
            sb.append("1");
        } else {
            if (m / 2 == 0) return;
            sb.append("(");
            recur(x, y, m / 2);
            recur(x, y + (m / 2), m / 2);
            recur(x + (m / 2), y, m / 2);
            recur(x + (m / 2), y + (m / 2), m / 2);
            sb.append(")");
        }
    }
  
    public static void main(String[] args) throws Exception {
        new Main().solution();
    }
}