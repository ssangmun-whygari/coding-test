import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int N = Integer.parseInt(br.readLine());
        int[] arr = new int[N];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }
        int nation = Integer.parseInt(br.readLine());

        int lo = 1;
        int hi = Arrays.stream(arr).max().orElse(0);
        int ans = 0;

        while (lo <= hi) {
            int mid = (lo + hi) / 2;
            if (check(mid, nation, arr) == true) {
                ans = Math.max(ans, mid);
                lo = mid + 1; // 더 높여도 되는 지 확인
            } else {
                hi = mid - 1;
            }
        }

        System.out.print(ans);
    }

    public static boolean check(int x, int nation, int[] locals) {
        // 상한값 x로 예산을 초과하지 않고 배분할 수 있는가?
        int total = 0;
        for (int budget : locals) {
            if (budget > x) {
                total += x;
            } else {
                total += budget;
            }
        }
        return total <= nation;
    }
}