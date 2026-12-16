import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        
        // arr[x], 카드 x개가 들어있는 카드팩의 가격
        int[] arr = new int[N + 1];
        for (int i = 1; i <= N; i++) {
            arr[i] = sc.nextInt();
        }

        int[] dp = new int[N + 1];
        // dp[0] = 0;

        for (int i = 1; i <= N; i++) {
            // i - 1, i - 2, i - 3, ... i - N
            for (int j = 1; j <= N; j++) {
                if (i - j >= 0) {
                    // dp[i - j] <- i - j개의 카드를 살 떄 최대 비용
                    // arr[j] <- j개의 카드가 들어있는 카드팩을 하나 사는 비용
                    dp[i] = Math.max(dp[i], dp[i - j] + arr[j]);
                }
            }
        }

        System.out.print(dp[N]);
    }
}