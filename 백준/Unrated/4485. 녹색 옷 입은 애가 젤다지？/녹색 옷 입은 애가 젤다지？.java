import java.util.*;
import java.io.*;

class Edge implements Comparable<Edge> {
    public int x, y;
    public int dist;

    Edge(int x, int y, int dist) {
        this.x = x;
        this.y = y;
        this.dist = dist;
    }

    @Override
    public int compareTo(Edge other) {
        return Integer.compare(this.dist, other.dist);
    }
}

public class Main {
    public static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    public static StringTokenizer st;
    public static int[] dx = new int[] {0, 1, 0, -1};
    public static int[] dy = new int[] {1, 0, -1, 0};
    public static int MAX_DIST = (int) (1e9); // 10억
    public static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws Exception {
        int k = 1;
        while (true) {
            int N = nextInt();
            if (N == 0) break;

            int[][] grid = new int[N][N];
            for (int i = 0; i < N; i++) {
                for (int j = 0; j < N; j++) {
                    grid[i][j] = nextInt();
                }
            }

            int ans = diijkstra(N, grid);
            sb.append(String.format("Problem %d: %d\n", k++, ans));
        }
        System.out.print(sb);
    }

    public static int diijkstra(int N, int[][] grid) {
        // 목적지 : (N - 1, N - 1)
        int[][] dist = new int[N][N];
        for (int i = 0; i < N; i++)
            Arrays.fill(dist[i], MAX_DIST);

        PriorityQueue<Edge> pq = new PriorityQueue<>();
        pq.add(new Edge(0, 0, grid[0][0]));
        while (!pq.isEmpty()) {
            Edge cur = pq.poll();

            if (dist[cur.x][cur.y] < cur.dist) {
                continue;
            }

            for (int i = 0; i < 4; i++) {
                int nx = cur.x + dx[i];
                int ny = cur.y + dy[i];

                if (nx >= 0 && nx < N && ny >= 0 && ny < N) {
                    int newDist = cur.dist + grid[nx][ny];
                    if (newDist < dist[nx][ny]) {
                        dist[nx][ny] = newDist;
                        pq.add(new Edge(nx, ny, newDist));
                    }
                }
            }
        }
        return dist[N - 1][N - 1];
    }

    public static int nextInt() throws Exception {
        if (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return Integer.parseInt(st.nextToken());
    }
}