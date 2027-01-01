import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine());

        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());
        int B = Integer.parseInt(st.nextToken());

        int[] arr = new int[N + 1];
        for (int i = 1; i <= N; i++) {
            arr[i] = 1;
        }

        while (B-- > 0) {
            arr[Integer.parseInt(br.readLine())] = 0;
        }

        int[] prefix = new int[N + 1];
        for (int i = 1; i <= N; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        int ans = N;
        for (int i = 0; i + K <= N; i++) {
            // prefix[i], prefix[i + K]
            ans = Math.min(K - (prefix[i + K] - prefix[i]), ans);
        }

        System.out.print(ans);
    }
}