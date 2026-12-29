import java.io.*;
import java.util.*;

class Edge  {
    public int x, y;
    public int dist;

    Edge(int x, int y, int dist) {
        this.x = x;
        this.y = y;
        this.dist = dist;
    }
}

public class Main {
    public static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    public static StringTokenizer st;
    public static int[][] grid;
    public static boolean[][] visited;
    public static int[] dx = new int[] {0, 1, 0, -1};
    public static int[] dy = new int[] {1, 0, -1, 0};
    public static int DIR_NUM = 4;
    public static int N;

    public static void main(String[] args) throws Exception {
        N = Integer.parseInt(br.readLine());

        grid = new int[N][N];
        for (int i = 0; i < N; i++) {
            String str = br.readLine();
            for (int j = 0; j < N; j++) {
                int cell = str.charAt(j) - '0';
                grid[i][j] = cell;
            }
        }
        
        visited = new boolean[N][N];

        Deque<Edge> deque = new ArrayDeque<>();
        deque.add(new Edge(0, 0, 0));

        int ans = 0;

        while (!deque.isEmpty()) {
            Edge cur = deque.pollFirst();

            if (visited[cur.x][cur.y]) continue;
            visited[cur.x][cur.y] = true;

            if (cur.x == N - 1 && cur.y == N - 1) {
                ans = cur.dist;
            }

            for (int i = 0; i < DIR_NUM; i++) {
                int nx = cur.x + dx[i];
                int ny = cur.y + dy[i];

                if (inRange(nx, ny)) {
                    int cell = grid[nx][ny];
                    if (cell == 0) { // 검은 방
                        deque.addLast(new Edge(nx, ny, cur.dist + 1));
                    } else { // 흰 방
                        deque.addFirst(new Edge(nx, ny, cur.dist));
                    }
                }
            }
        }

        System.out.print(ans);
    }

    public static boolean inRange(int x, int y) {
        return x >= 0 && x < N && y >= 0 && y < N;
    }
}