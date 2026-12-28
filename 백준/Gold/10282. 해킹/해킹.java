import java.util.*;
import java.io.*;

class Edge implements Comparable<Edge> {
    public int dest, dist;

    Edge(int _dest, int _dist) {
        dest = _dest;
        dist = _dist;
    }

    @Override
    public int compareTo(Edge other) {
        return Integer.compare(this.dist, other.dist);
    }
}


public class Main {
    public static StringTokenizer st;
    public static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    public static int MAX_DIST = 100_000_000; // 1억
    public static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws Exception {
        int tc = nextInt();
        while (tc-- > 0) {
            int N = nextInt();
            int D = nextInt();
            int C = nextInt();

            List<Edge>[] edges = new ArrayList[N + 1];
            for (int i = 1; i <= N; i++)
                edges[i] = new ArrayList<>();

            while (D-- > 0) {
                int u = nextInt();
                int v = nextInt();
                int cost = nextInt();
                edges[v].add(new Edge(u, cost));
            }

            int[] entry = diijkstra(N, C, edges);

            sb.append(entry[0] + " " + entry[1] + "\n");
        }
        System.out.print(sb.toString());
    }

    public static int nextInt() throws Exception {
        if (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return Integer.parseInt(st.nextToken());
    }

    public static int[] diijkstra(int N, int C, List<Edge>[] edges) {
        int[] dist = new int[N + 1]; // 컴퓨터 : 1 ~ N번
        Arrays.fill(dist, MAX_DIST);
        dist[C] = 0;
        boolean[] visited = new boolean[N + 1];

        PriorityQueue<Edge> pq = new PriorityQueue<>();
        pq.add(new Edge(C, 0));

        Edge last = null;
        while (!pq.isEmpty()) {
            Edge cur = pq.poll();

            if (visited[cur.dest] == true) continue;
            visited[cur.dest] = true;
            last = cur;

            for (Edge next : edges[cur.dest]) {
                int newDist = cur.dist + next.dist;
                if (dist[next.dest] > newDist) {
                    dist[next.dest] = newDist;
                    pq.add(new Edge(next.dest, newDist));
                }
            }
        }

        // 감염되는 컴퓨터 수 : cnt, 최단거리 : dist[N] 
        int cnt = 0;
        for (int i = 1; i <= N; i++) {
            if (visited[i]) cnt++;
        }
        
        return new int[] {cnt, dist[last.dest]};
    }
}