import java.io.*;
import java.util.*;

public class Main {
    public static StringTokenizer st;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int R = Integer.parseInt(st.nextToken());

        int[][] grid = new int[N][M];
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < M; j++) {
                grid[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        st = new StringTokenizer(br.readLine());
        while (R-- > 0) {
            int op = Integer.parseInt(st.nextToken());
            switch (op) {
                case 1:
                    grid = op1(grid);
                    break;
                case 2:
                    grid = op2(grid);
                    break;
                case 3:
                    grid = op3(grid);
                    break;
                case 4:
                    grid = op4(grid);
                    break;
                case 5:
                    grid = op5(grid);
                    break;
                case 6:
                    grid = op6(grid);
                    break;
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                sb.append(grid[i][j] + " ");
            }
            sb.append("\n");
        }
        System.out.print(sb);
    }

    // 상하반전
    public static int[][] op1(int[][] grid) {
        int R = grid.length;
        int C = grid[0].length;
        int[][] newGrid = new int[R][C];

        for (int x = 0; x < R; x++) {
            for (int y = 0; y < C; y++) {
                newGrid[R - 1 - x][y] = grid[x][y];
            }
        }
        return newGrid;
    }

    // 좌우반전
    public static int[][] op2(int[][] grid) {
        int R = grid.length;
        int C = grid[0].length;
        int[][] newGrid = new int[R][C];

        for (int y = 0; y < C; y++) {
            for (int x = 0; x < R; x++) {
                newGrid[x][C - 1 - y] = grid[x][y];
            }
        }
        return newGrid;
    }

    // 오른쪽으로 90도 회전
    public static int[][] op3(int[][] grid) {
        int R = grid.length;
        int C = grid[0].length;
        int[][] newGrid = new int[C][R];

        for (int x = 0; x < R; x++) {
            for (int y = 0; y < C; y++) {
                newGrid[y][R - 1 - x] = grid[x][y];
            }
        }
        return newGrid;
    }

    // 왼쪽으로 90도 회전
    public static int[][] op4(int[][] grid) {
        int R = grid.length;
        int C = grid[0].length;
        int[][] newGrid = new int[C][R];

        for (int x = 0; x < R; x++) {
            for (int y = 0; y < C; y++) {
                newGrid[C - 1 - y][x] =  grid[x][y];
            }
        }
        return newGrid;
    }

    // 1 -> 2, 2 -> 3, 3 -> 4, 4 -> 1
    public static int[][] op5(int[][] grid) {
        int R = grid.length;
        int C = grid[0].length;
        int[][] newGrid = new int[R][C];

        for (int x = 0; x < R / 2; x++) {
            for (int y = 0; y < C / 2; y++) {
                newGrid[x][y + (C / 2)] = grid[x][y];
            }
        }
        for (int x = 0; x < R / 2; x++) {
            for (int y = C / 2; y < C; y++) {
                newGrid[x + (R / 2)][y] = grid[x][y];
            }
        }
        for (int x = R / 2; x < R; x++) {
            for (int y = C / 2; y < C; y++) {
                newGrid[x][y - (C / 2)] = grid[x][y];
            }
        }
        for (int x = R / 2; x < R; x++) {
            for (int y = 0; y < C / 2; y++) {
                newGrid[x - (R / 2)][y] = grid[x][y];
            }
        }
        return newGrid;
    }

    public static int[][] op6(int[][] grid) {
        int R = grid.length;
        int C = grid[0].length;
        int[][] newGrid = new int[R][C];

        for (int x = 0; x < R / 2; x++) {
            for (int y = 0; y < C / 2; y++) {
                newGrid[x + (R / 2)][y] = grid[x][y];
            }
        }
        for (int x = R / 2; x < R; x++) {
            for (int y = 0; y < C / 2; y++) {
                newGrid[x][y + (C / 2)] = grid[x][y];
            }
        }
        for (int x = R / 2; x < R; x++) {
            for (int y = C / 2; y < C; y++) {
                newGrid[x - (R / 2)][y] = grid[x][y];
            }
        }
        for (int x = 0; x < R / 2; x++) {
            for (int y = C / 2; y < C; y++) {
                newGrid[x][y - (C / 2)] = grid[x][y];
            }
        }
        return newGrid;
    }
}