import java.io.*;
import java.util.*;

public class Main {
    public static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    public static StringTokenizer st;
    public static StringBuilder sb = new StringBuilder();
    public static int n;
    public static int m;
    public static int[] arr;
    public static List<Integer> list = new ArrayList<>();
    public static Set<Integer> set = new HashSet<>();

    public static void main(String[] args) throws IOException {
        st = new StringTokenizer(br.readLine());

        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());

        arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = i + 1;
        }

        recur(0);

        System.out.print(sb);
    }

    public static void recur(int depth) {
        if (depth == m) {
            addItem(list);
            return;
        }

        for (int i = 1; i <= n; i++) {
            if (set.contains(i)) {
                continue;
            }

            list.add(i);
            set.add(i);
            recur(depth + 1);
            list.remove(list.size() - 1);
            set.remove(i);
        }
    }

    public static void addItem(List<Integer> list) {
        for (int i = 0; i < list.size(); i++) {
            sb.append(list.get(i) + " ");
        }
        sb.append("\n");
    }
}