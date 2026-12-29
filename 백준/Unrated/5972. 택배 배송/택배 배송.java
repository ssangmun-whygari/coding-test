import java.util.*;
import java.io.*;

class Edge implements Comparable<Edge> {
    public int dest, cost;

    Edge(int _dest, int _cost) {
        dest = _dest;
        cost = _cost;
    }

    public int compareTo(Edge other) {
        return Integer.compare(this.cost, other.cost);
    }
}

public class Main {
    public static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    public static StringTokenizer st;
    public static List<Edge>[] edges;
    public static int MAX_DIST = (int) (1e8);

    public static void main(String[] args) throws Exception {
        int N = nextInt();
        int M = nextInt();

        edges = new ArrayList[N + 1];
        for (int i = 1; i <= N; i++) 
            edges[i] = new ArrayList<>();

        for (int i = 0; i < M; i++) {
            int u = nextInt();
            int v = nextInt();
            int cost = nextInt();
            edges[u].add(new Edge(v, cost));
            edges[v].add(new Edge(u, cost));
        }

        int[] dist = new int[N + 1];
        Arrays.fill(dist, MAX_DIST);
        dist[1] = 0;

        PriorityQueue<Edge> pq = new PriorityQueue<>();
        pq.add(new Edge(1, 0));

        while (!pq.isEmpty()) {
            Edge now = pq.poll();

            // now.dest, now.cost
            if (dist[now.dest] < now.cost) {
                continue;
            }

            for (Edge next : edges[now.dest]) {
                int newDist = next.cost + now.cost;
                if (dist[next.dest] > newDist) {
                    dist[next.dest] = newDist;
                    pq.add(new Edge( next.dest, newDist));
                }
            }
        }

        System.out.print(dist[N]);
    }

    public static int nextInt() throws Exception {
        if (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return Integer.parseInt(st.nextToken());
    }
}