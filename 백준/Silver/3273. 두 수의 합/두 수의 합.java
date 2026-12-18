import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());

        StringTokenizer st = new StringTokenizer(br.readLine());
        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int x = Integer.parseInt(br.readLine());

        int[] counterpatrs = new int[N];
        for (int i = 0; i < N; i++) {
            counterpatrs[i] = x - arr[i];
        }
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < N; i++) {
            set.add(arr[i]);
        }


        int ans = 0;
        for (int i = 0; i < N; i++) {
            if (set.contains(counterpatrs[i])) {
                ans += 1;
            }
        }

        System.out.print(ans / 2);
    }
}