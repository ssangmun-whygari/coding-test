import java.io.*;
import java.util.*;

class Node {
    public int value;
    public int dist;
    public Node(int v, int d) {
        this.value = v;
        this.dist = d;
    }
}

public class Main {
    public static List<Integer>[] adjList;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());
        int x = Integer.parseInt(st.nextToken());
        int y = Integer.parseInt(st.nextToken());
    
        adjList = new ArrayList[N + 1]; // 1 ~ N
        for (int i = 1; i <= N; i++) {
            adjList[i] = new ArrayList<Integer>();
        }

        int M = Integer.parseInt(br.readLine());
        for (int i = 0; i < M; i++) {
            st = new StringTokenizer(br.readLine());
            int u = Integer.parseInt(st.nextToken());
            int v = Integer.parseInt(st.nextToken());
            adjList[u].add(v);
            adjList[v].add(u);
        }


        boolean[] visited = new boolean[N + 1];
        Queue<Node> queue = new ArrayDeque<>();
        queue.add(new Node(x, 0));
        visited[x] = true;

        int chonsu = -1;
        while (!queue.isEmpty()) {
            Node now = queue.poll();

            if (now.value == y) {
                chonsu = now.dist;
                break;
            }

            for (int next : adjList[now.value]) {
                if (visited[next]) continue;
                visited[next] = true;
                queue.add(new Node(next, now.dist + 1));
            }
        }

        System.out.print(chonsu);
    }
}