import java.io.*;
import java.util.*;

class Pair {
    public int x, y;
    Pair(int _x, int _y) {
        this.x = _x;
        this.y = _y;
    }
}

public class Main {
    public static StringTokenizer st;
    public static int N;
    public static int L;
    public static int R;
    public static int[][] grid;
    public static boolean[][] visited;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        L = Integer.parseInt(st.nextToken());
        R = Integer.parseInt(st.nextToken());

        grid = new int[N][N];
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < N; j++) {
                grid[i][j] = Integer.parseInt(st.nextToken());
            }
        }
        visited = new boolean[N][N];

        int cnt = 0;
        while (simulate() == true) {
            cnt++;
        }

        System.out.print(cnt);
    }

    public static boolean simulate() {
        for (int i = 0; i < N; i++)
            for (int j = 0; j < N; j++)
                visited[i][j] = false;

        Queue<Pair> queue = new ArrayDeque<>();
        int[] dx = new int[] {0, 1, 0, -1};
        int[] dy = new int[] {1, 0, -1, 0};

        Stack<List<Pair>> job = new Stack<>();
        Stack<Integer> sums = new Stack<>();
        
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                if (!visited[i][j]) {
                    visited[i][j] = true;
                    queue.add(new Pair(i, j));
                    int sum = grid[i][j];
                    job.push(new ArrayList<>());

                    while (!queue.isEmpty()) {
                        Pair cur = queue.poll();
                        job.peek().add(cur);
                        for (int k = 0; k < 4; k++) {
                            int nx = cur.x + dx[k];
                            int ny = cur.y + dy[k];
                            if (!inRange(nx, ny, N)) continue;
                            if (visited[nx][ny]) continue;
                            int diff = Math.abs(grid[nx][ny] - grid[cur.x][cur.y]);
                            if (diff >= L && diff <= R) {
                                visited[nx][ny] = true;
                                sum += grid[nx][ny];
                                queue.add(new Pair(nx, ny));
                            }
                        }
                    }
                    sums.push(sum);
                }
            }
        }

        boolean result = false;

        while (!job.isEmpty()) {
            List<Pair> list = job.pop();
            if (list.size() >= 2) result = true;
            int num = sums.pop() / list.size();
            for (Pair p : list) {
                grid[p.x][p.y] = num;
            }
        }

        return result;
    }

    public static boolean inRange(int x, int y, int n) {
        return x >= 0 && x < n && y >= 0 && y < n;
    }
}