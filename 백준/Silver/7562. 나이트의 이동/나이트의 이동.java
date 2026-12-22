import java.util.*;
import java.io.*;


class Pos {
    public int x, y, depth;

    Pos(int x, int y, int d) {
        this.x = x;
        this.y = y;
        this.depth = d;
    }
}


public class Main {
    public static Queue<Pos> queue = new ArrayDeque<>();
    public static int[] dx = new int[] {-1, -2, -2, -1, 1, 2, 2, 1};
    public static int[] dy = new int[] {-2, -1, 1, 2, 2, 1, -1, -2};
    public static int DIR_NUM = 8;
    public static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int tc = Integer.parseInt(br.readLine());
        while (tc-- > 0) {
            int N = Integer.parseInt(br.readLine());
            st = new StringTokenizer(br.readLine());
            int sx = Integer.parseInt(st.nextToken());
            int sy = Integer.parseInt(st.nextToken());
            st = new StringTokenizer(br.readLine());
            int ex = Integer.parseInt(st.nextToken());
            int ey = Integer.parseInt(st.nextToken());

            queue.clear();
            queue.add(new Pos(sx, sy, 0));
            boolean[][] visited = new boolean[N][N];
            visited[sx][sy] = true;

            int dist = 0;
            // BFS
            while (!queue.isEmpty()) {
                Pos cur = queue.poll();

                if (cur.x == ex && cur.y == ey) {
                    dist = cur.depth;
                    break;
                }

                for (int i = 0; i < DIR_NUM; i++) {
                    int nx = cur.x + dx[i];
                    int ny = cur.y + dy[i];
                    if (!inRange(nx, ny, N)) continue;
                    if (visited[nx][ny]) continue;
                    visited[nx][ny] = true;
                    queue.add(new Pos(nx, ny, cur.depth + 1));
                }
            }
            sb.append(dist + "\n");
        }

        System.out.print(sb.toString());
    }

    public static boolean inRange(int x, int y, int N) {
        return x >= 0 && x < N && y >= 0 && y < N;
    }
}