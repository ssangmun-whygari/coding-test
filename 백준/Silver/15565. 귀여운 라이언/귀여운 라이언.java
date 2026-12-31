import java.io.*;
import java.util.*;

public class Main {
    public static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    public static StringTokenizer st;
    public static void main(String[] args) throws Exception {
        int N = nextInt();
        int K = nextInt();
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = nextInt();
        }

        int cnt = 0;
        int i = 0;
        int ans = Integer.MAX_VALUE;
        for (int j = 0; j < N; j++) {
            while (i < N && cnt < K) {
                if (arr[i] == 1) cnt++;
                i++;
            }

            if (cnt >= K) {
                ans = Math.min(ans, i - j);
            }

            // j가 전진하기 전에 arr[j]가 0이면 뺸다
            if (arr[j] == 1) cnt--;
        }

        System.out.print(ans == Integer.MAX_VALUE ? -1 : ans);
    }

    public static int nextInt() throws Exception {
        if (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return Integer.parseInt(st.nextToken());
    }
}
