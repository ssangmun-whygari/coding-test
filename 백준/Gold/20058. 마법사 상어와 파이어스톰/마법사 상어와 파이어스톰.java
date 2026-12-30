import java.io.*;
import java.util.*;

class Pair {
    public int x, y;
    Pair(int x, int y) {
        this.x = x;
        this.y = y;
    }
}

public class Main {
    public static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    public static StringTokenizer st;
    public static int N;
    public static int M;
    public static int[] dx = new int[] {0, 1, 0, -1};
    public static int[] dy = new int[] {1, 0, -1, 0};

    public static void main(String[] args) throws Exception {
        N = nextInt();
        int Q = nextInt();

        M = (int) Math.pow(2, N);
        int[][] grid = new int[M][M];

        for (int i = 0; i < M; i++) {
            for (int j = 0; j < M; j++) {
                grid[i][j] = nextInt();
            }
        }

        // int[][] sample = new int[][] {
        //     {0, 0, 0, 0, 0},
        //     {0, 1, 2, 3, 0},
        //     {0, 4, 5, 6, 0},
        //     {0, 7, 8, 9, 0},
        //     {0, 0, 0, 0, 0}
        // };
        // int[][] newSample = new int[5][5];

        // rotate(1, 1, 3, sample, newSample);
        // print(sample);
        // print(newSample);
        
        while (Q-- > 0) {
            int L = nextInt();
            int interval = (int) Math.pow(2, L);
            int[][] newGrid = new int[M][M];
            for (int i = 0; i < M; i += interval) {
                for (int j = 0; j < M; j += interval) {
                    rotate(i, j, interval, grid, newGrid);
                }
            }
            grid = newGrid;

            // print(grid);

            grid = defreeze(grid);

            // print(grid);
        }

        System.out.println(getIceSum(grid));
        System.out.println(getMegaIce(grid));
    }

    // 남아있는 얼음 덩어리 중 큰 덩어리 구하기
    public static int getMegaIce(int[][] grid) {
        boolean[][] visited = new boolean[M][M];
        int maxVal = 0;
        
        for (int x = 0; x < M; x++) {
            for (int y = 0; y < M; y++) {
                if (visited[x][y] || grid[x][y] <= 0) continue;
                
                // bfs
                Queue<Pair> queue = new ArrayDeque<>();
                queue.add(new Pair(x, y));
                visited[x][y] = true;
                int cnt = 1;

                while (!queue.isEmpty()) {
                    Pair cur = queue.poll();
                    for (int d = 0; d < 4; d++) {
                        int nx = cur.x + dx[d];
                        int ny = cur.y + dy[d];
                        if (!inRange(nx, ny) || visited[nx][ny] || grid[nx][ny] <= 0) continue;
                        visited[nx][ny] = true;
                        queue.add(new Pair(nx, ny));
                        cnt++;
                    }
                }

                maxVal = Math.max(maxVal, cnt);
            }
        }
        return maxVal;
    }

    

    // 남아있는 얼음의 합 구하기
    public static int getIceSum(int[][] grid) {
        int sum = 0;
        for (int i = 0; i < M; i++) {
            for (int j = 0; j < M; j++) {
                sum += grid[i][j];
            }
        }
        return sum;
    }

    // 얼음 감소시키기
    public static int[][] defreeze(int[][] grid) {
        int[][] newGrid = new int[M][M];

        for (int i = 0; i < M; i++) {
            for (int j = 0; j < M; j++) {
                int iceCell = 0;
                for (int d = 0; d < 4; d++) {
                    int nx = i + dx[d];
                    int ny = j + dy[d];
                    if (inRange(nx, ny) && grid[nx][ny] > 0) {
                        iceCell++;
                    }
                }
                if (iceCell < 3) {
                    newGrid[i][j] = Math.max(grid[i][j] - 1, 0);
                } else {
                    newGrid[i][j] = grid[i][j];
                }
            }
        }

        return newGrid;
    }

    // 시계 방향으로 90도 회전
    public static void rotate(int x, int y, int len, int[][] grid, int[][] newGrid) {
        for (int i = 0; i < len; i++) {
            for (int j = 0; j < len; j++) {
                newGrid[x + j][y + len - 1 - i] = grid[x + i][y + j];
            }
        }
    }

    public static boolean inRange(int x, int y) {
        return x >= 0 && x < M && y >= 0 && y < M;
    }

    public static void print(int[][] grid) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                sb.append(grid[i][j] + " ");
            }
            sb.append("\n");
        }
        System.out.println(sb);
    }


    public static int nextInt() throws Exception {
        if (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return Integer.parseInt(st.nextToken());
    }
}