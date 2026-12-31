import java.io.*;
import java.util.*;

public class Main {
    public static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    public static StringTokenizer st;

    public static void main(String[] args) throws Exception {
        int N = nextInt();
        int d = nextInt();
        int k = nextInt();
        int c = nextInt();

        int[] belt = new int[N];
        for (int i = 0; i < N; i++)
            belt[i] = nextInt();

        Set<Integer> set = new HashSet<>();
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < k; i++) {
            set.add(belt[i]);
            map.put(belt[i], map.getOrDefault(belt[i], 0) + 1);
        }
        set.add(c);
        map.put(c, map.getOrDefault(c, 0) + 1);
        int ans = set.size();
        // System.out.println("map : " + map);
        // System.out.println(set);

        for (int i = 0; i < N; i++) {
            map.put(belt[i], map.getOrDefault(belt[i], 0) -1);
            if (map.getOrDefault(belt[i], 0) == 0) {
                set.remove(belt[i]);
            }
            set.add(belt[(i + k) % N]);
            map.put(belt[(i + k) % N], map.getOrDefault(belt[(i + k) % N], 0) + 1);
            // System.out.println("map : " + map);

            ans = Math.max(ans, set.size());
            // System.out.println(set);
        }

        System.out.print(ans);
    }

    public static int nextInt() throws Exception {
        if (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return Integer.parseInt(st.nextToken());
    }
}