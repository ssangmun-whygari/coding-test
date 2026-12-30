import java.util.*;
import java.io.*;

class Edge {
    public int dest;
    public int limit;

    Edge(int dest, int limit) {
        this.dest = dest;
        this.limit = limit;
    }
}

public class Main {
    public static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    public static StringTokenizer st;
    public static Queue<Edge> queue = new ArrayDeque<>();
    public static List<Edge>[] edges;
    public static int MAX_N = 100_000;
    public static boolean[] visited = new boolean[MAX_N + 1];

    public static void main(String[] args) throws Exception {
        int N = nextInt();
        int M = nextInt();

        edges = new ArrayList[MAX_N + 1];
        for (int i = 1; i <= MAX_N; i++) {
            edges[i] = new ArrayList<>();
        }

        while (M-- > 0) {
            int u = nextInt();
            int v = nextInt();
            int limit = nextInt();
            edges[u].add(new Edge(v, limit));
            edges[v].add(new Edge(u, limit));
        }

        int start = nextInt();
        int end = nextInt();

        int low = 1;
        int high = (int) 1e9;
        int ans = 0;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (check(mid, start, end)) {
                ans = Math.max(ans, mid);
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.print(ans);
    }

    // start 점에서 end로 이동할 때 limit 중량 제한으로 이동이 가능한가?
    public static boolean check(int limit, int start, int end) {
        Arrays.fill(visited, false);
        queue.clear();

        queue.add(new Edge(start, -1));
        visited[start] = true;
        while (!queue.isEmpty()) {
            Edge cur = queue.poll();

            for (Edge next : edges[cur.dest]) {
                if (next.limit < limit) continue;
                if (visited[next.dest]) continue;
                visited[next.dest] = true;
                queue.add(next);
            }
        }

        return visited[end];
    }

    public static int nextInt() throws Exception {
        if (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return Integer.parseInt(st.nextToken());
    }
}