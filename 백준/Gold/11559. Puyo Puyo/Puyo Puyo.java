import java.io.*;
import java.util.*;

class Pair {
    public int x, y;
    Pair(int _x, int _y) {
        x = _x;
        y = _y;
    }
}

public class Main {
    public static int H = 12;
    public static int W = 6;
    public static char[][] grid = new char[H][W];
    public static boolean[][] visited = new boolean[H][W];
    public static boolean[][] bomb = new boolean[H][W];
    public static int[] dx = new int[] {0, 1, 0, -1};
    public static int[] dy = new int[] {1, 0, -1, 0};
    public static int DIR_NUM = 4;
    public static int recur_cnt = 0;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        for (int i = 0; i < H; i++) {
            String row = br.readLine();
            for (int j = 0; j < W; j++) {
                grid[i][j] = row.charAt(j);
            }
        }
        // System.out.println(printGrid(grid));

        int ans = 0;
        while (true) { 
            boolean result = simulate();
            if (result == true) {
                ans++;
            } else {
                break;
            }
        }

        System.out.print(ans);
    }

    public static boolean simulate() {
        clearGrid(visited);
        clearGrid(bomb);

        boolean bombed = false;
        for (int i = 0; i < H; i++) {
            for (int j = 0; j < W; j++) {
                if (grid[i][j] != '.' && !visited[i][j]) {
                    visited[i][j] = true;
                    List<Pair> list = new ArrayList<>();
                    list.add(new Pair(i, j));
                    recur(grid[i][j], i, j, list);
                    
                    if (list.size() >= 4) {
                        bombed = true;
                        for (Pair p : list) {
                            bomb[p.x][p.y] = true;
                        }
                    }
                }
            }
        }

        for (int i = 0; i < H; i++) {
            for (int j = 0; j < W; j++) {
                if (bomb[i][j] == true) {
                    grid[i][j] = '.';
                }
            }
        }

        // 중력 적용
        char[][] temp = new char[H][W];
        for (int y = 0; y < W; y++) {
            int i = H - 1;
            for (int x = H - 1; x >= 0; x--) {
                if (grid[x][y] != '.') {
                    temp[i--][y] = grid[x][y];
                }
            }
            for (int x = i; x >= 0; x--) {
                temp[x][y] = '.';
            }
        }
        grid = temp;
        // System.out.println("=================");
        // System.out.print(printGrid(grid));
        // System.out.println("=================");

        return bombed;
    }

    public static void recur(char ch, int x, int y, List<Pair> list) {
        for (int i = 0; i < DIR_NUM; i++) {
            int nx = x + dx[i];
            int ny = y + dy[i];
            if (inRange(nx, ny) && grid[nx][ny] == ch && !visited[nx][ny]) {
                visited[nx][ny] = true;
                list.add(new Pair(nx, ny));
                recur(ch, nx, ny, list);
            }
        }
    }

    public static boolean inRange(int x, int y) {
        return x >= 0 && x < H && y >= 0 && y < W;
    }

    public static void clearGrid(boolean[][] grid) {
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                grid[i][j] = false;
            }
        }
    }

    public static String printGrid(char[][] grid) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                sb.append(grid[i][j]);
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}