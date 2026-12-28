import java.io.*;
import java.util.*;

class Edge implements Comparable<Edge> {
    public int dest;
    public int cost;
    Edge(int _dest, int _cost) {
        dest = _dest;
        cost = _cost;
    }

    @Override
    public int compareTo(Edge other) {
        return Integer.compare(this.cost, other.cost);
    }
}

public class Main {
    public static Map<Integer, List<Edge>> edges;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int D = Integer.parseInt(st.nextToken());

        int[] start = new int[N];
        int[] end = new int[N];
        int[] cost = new int[N];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            start[i] = Integer.parseInt(st.nextToken());
            end[i] = Integer.parseInt(st.nextToken());
            cost[i] = Integer.parseInt(st.nextToken());
        }

        edges = new HashMap<>();

        // 0 -> {S}
        edges.put(0, new ArrayList<>());
        for (int s : start) {
            if (s > 0) {
                edges.get(0).add(new Edge(s, s - 0));
            }
        }

        // 0 -> {E}
        for (int e : end) {
            if (e > 0) {
                edges.get(0).add(new Edge(e, e - 0));
            }
        }

        // {S} -> {E} (지름길)
        for (int i = 0; i < N; i++) {
            edges.putIfAbsent(start[i], new ArrayList<>());
            edges.get(start[i]).add(new Edge(end[i], cost[i]));
        }

        // {E} -> {S}
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                edges.putIfAbsent(end[j], new ArrayList<>());
                if (start[i] - end[j] > 0) {
                    edges.get(end[j]).add(new Edge(start[i], start[i] - end[j]));
                }
            }
        }

        // {S} -> D
        for (int s : start) {
            if (D - s > 0) {
                edges.get(s).add(new Edge(D, D - s));
            }
        }

        // {E} -> D
        for (int e : end) {
            if (D - e > 0) {
                edges.get(e).add(new Edge(D, D - e));
            }
        }

        // 0 -> D
        edges.get(0).add(new Edge(D, D - 0));

        int[] dist = new int[100_000 + 1];
        Arrays.fill(dist, 100_000);
        dist[0] = 0;
        
        boolean[] visited = new boolean[100_000 + 1];

        PriorityQueue<Edge> pq = new PriorityQueue<>();
        pq.add(new Edge(0, 0));

        while (!pq.isEmpty()) {
            Edge cur = pq.poll();
            visited[cur.dest] = true;

            if (edges.get(cur.dest) == null) continue;
            for (Edge next : edges.get(cur.dest)) {
                if (!visited[next.dest] && dist[next.dest] > dist[cur.dest] + next.cost) {
                    dist[next.dest] = dist[cur.dest] + next.cost;
                    pq.add(new Edge(next.dest, dist[next.dest]));
                }
            }
        }

        System.out.print(dist[D]);
    }
}