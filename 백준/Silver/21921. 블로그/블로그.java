import java.io.*;
import java.util.*;

public class Main {
    public static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    public static StringTokenizer st;
    public static void main(String[] args) throws Exception {
        st = new StringTokenizer(br.readLine());
        
        int N = Integer.parseInt(st.nextToken());
        int X = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int window = 0;
        for (int i = 0; i < X; i++)
            window += arr[i];

        int max = window;
        int maxCnt = 1;

        for (int i = 0; i < N; i++) {
            if (i + X >= N) break;

            window -= arr[i];
            window += arr[i + X];

            if (max < window) {
                max = window;
                maxCnt = 1;
            } else if (max == window) {
                maxCnt++;
            }
        }
        
        if (max <= 0) {
            System.out.println("SAD");
        } else {
            System.out.println(max);
            System.out.println(maxCnt);
        }
    }
}