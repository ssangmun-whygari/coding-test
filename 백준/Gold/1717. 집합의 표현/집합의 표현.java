import java.util.*;
import java.io.*;

public class Main {
    public static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    public static StringTokenizer st = null;
    public static StringBuilder sb = new StringBuilder();
    public static void main(String[] args) throws Exception {
        int n = nextInt();
        int m = nextInt();

        int[] parent = new int[n + 1]; // 1 ~ n
        for (int i = 1; i <= n; i++)
            parent[i] = i;

        for (int i = 0; i < m; i++) {
            int cmd = nextInt();
            int x = nextInt(); int y = nextInt();
            if (cmd == 0) { // 집합을 합친다.
                union(x, y, parent);
            } else if (cmd == 1) {  // 두 원소가 같은 집합에 들어있는가?
                boolean same = find(x, parent) == find(y, parent);
                sb.append(same ? "YES" : "NO");
                sb.append("\n");
            } else {
                throw new RuntimeException("예상 외 입력");
            }
        }

        System.out.print(sb.toString());
    }

    public static int find(int x, int[] parent) {
        if (parent[x] == x) return x;
        return parent[x] = find(parent[x], parent);
    }

    public static void union(int x, int y, int[] parent) {
        parent[find(x, parent)] = find(y, parent);
    }


    public static int nextInt() throws Exception {
        if (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return Integer.parseInt(st.nextToken());
    }
}