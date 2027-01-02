import java.io.*;
import java.util.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    public static void main(String[] args) throws Exception {
        int N = nextInt();
        int K = nextInt();

        int[] arr = new int[N + 1];
        for (int i = 1; i <= N; i++) {
            arr[i] = nextInt();
        }

        int[] prefix = new int[N + 1];
        for (int i = 1; i <= N; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        // prefix 배열에서 목표값(key)이 몇 번 등장했는가?
        Map<Integer, Integer> map = new HashMap<>();

        long cnt = 0;
        for (int i = 1; i <= N; i++) {
            // map을 동적으로 갱신
            map.put(prefix[i - 1], map.getOrDefault(prefix[i - 1], 0) + 1);

            // (i에서의 부분합) - (i보다 앞선 위치의 부분합) = K
            // prefix[i] - K = target
            int target = prefix[i] -  K;

            if (!map.containsKey(target)) continue;
            cnt += map.get(target);
        }
        System.out.print(cnt);
    }

    public static int nextInt() throws Exception {
        if (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return Integer.parseInt(st.nextToken());
    }
}