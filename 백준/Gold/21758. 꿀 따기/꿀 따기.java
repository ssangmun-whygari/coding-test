import java.io.*;
import java.util.*;

public class Main {
    public static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    public static StringTokenizer st;
    public static void main(String[] args) throws Exception {
        int N = Integer.parseInt(br.readLine());
        st = new StringTokenizer(br.readLine());
        int[] arr = new int[N + 1];
        for (int i = 1; i <= N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int[] prefix = new int[N + 1];
        for (int i = 1; i <= N; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }

        int maxHoney = 0;

        // 2 ~ N - 1번째 장소에 벌통을 둔다고 가정
        // 그럼 양끝에 벌을 두어야 최대임
        for (int i = 2; i <= N - 1; i++) {
            int left = prefix[i] - prefix[1]; // 2번쨰 장소부터 i번쨰 장소까지
            int right = prefix[N - 1] - prefix[i - 1]; // i번째 장소부터 N번쨰 장소까지
            maxHoney = Math.max(left + right, maxHoney);
        }

        // 맨 오른쪽(N번째) 장소에 벌통을 둔다
        // 1번쨰 장소에 벌을 둔다.
        // 2번째 벌은 그 사이 장소에 아무데나 둔다.
        for (int i = 2; i <= N - 1; i++) {
            int leftMost = prefix[N] - prefix[1] - arr[i];
            int another = prefix[N] - prefix[i];
            maxHoney = Math.max(leftMost + another, maxHoney);
        }

        // 맨 왼쪽(1번째) 장소에 벌통을 둔다.
        // 맨 오른쪽(N번째) 장소에 벌을 둔다.
        // 2번째 벌은 그 사이 장소에 아무데나 둔다.
        for (int i = 2; i <= N - 1; i++) {
            int rightMost = prefix[N - 1] - arr[i];
            int another = prefix[i - 1];
            maxHoney = Math.max(rightMost + another, maxHoney);
        }

        System.out.println(maxHoney);
    }
}