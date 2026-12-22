import java.util.*;
import java.io.*;

class Pair {
    public int id, depth;
    Pair(int id, int depth) {
        this.id = id;
        this.depth = depth;
    }
}

public class Main {
    public static List<Integer> ans = new ArrayList<>();
    public static List<Integer>[] edges;
    public static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int M = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken()); // 목표 거리
        int X = Integer.parseInt(st.nextToken()); // 시작 정점

        edges = new ArrayList[N + 1]; // 1 ~ N
        for (int i = 1; i <= N; i++) {
            edges[i] = new ArrayList<Integer>();
        }

        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            edges[u].add(v);
        }

        boolean[] visited = new boolean[N + 1];

        Queue<Pair> queue = new ArrayDeque<>();
        queue.add(new Pair(X, 0));
        visited[X] = true;

        while (!queue.isEmpty()) {
            Pair cur = queue.poll();
            if (cur.depth == K) {
                ans.add(cur.id);
            }

            for (int next : edges[cur.id]) {
                if (visited[next]) continue;
                visited[next] = true;
                queue.add(new Pair(next, cur.depth + 1));
            }
        }

        if (ans.isEmpty()) {
            sb.append(-1);
        } else {
            Collections.sort(ans);
            for (int element : ans) {
                sb.append(element + "\n");
            }
        }

        System.out.print(sb.toString());
    }
}