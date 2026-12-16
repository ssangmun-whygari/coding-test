import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int N = Integer.parseInt(br.readLine());

        int[] dist = new int[N - 1];
        int[] cost = new int[N];

        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N - 1; i++) {
            dist[i] = Integer.parseInt(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            cost[i] = Integer.parseInt(st.nextToken());
        }

        int[] arr = new int[N - 1];
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < N - 1; i++) {
            if (min > cost[i]) {
                min = cost[i];
            }
            arr[i] = min;
        }

        // System.out.println("arr : " + Arrays.toString(arr));
        // System.out.println("dist : " + Arrays.toString(dist));

        long ans = 0;
        for (int i = 0; i < N - 1; i++) {
            ans += ((long) dist[i] * arr[i]);
        }
        System.out.print(ans);
    }    
}