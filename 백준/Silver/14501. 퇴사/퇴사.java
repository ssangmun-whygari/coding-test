import java.io.*;
import java.util.*;

public class Main {
    public static int[] time;
    public static int[] price;
    public static int N;
    public static int ans = Integer.MIN_VALUE;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        N = Integer.parseInt(br.readLine());
        time = new int[N];
        price = new int[N];

        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            time[i] = Integer.parseInt(st.nextToken());
            price[i] = Integer.parseInt(st.nextToken());
        }

        boolean[] selected = new boolean[N];

        recur(-1, selected);

        System.out.print(ans);
    }

    public static void recur(int curIdx, boolean[] selected) {
        if (curIdx >= N - 1) {
            int profit = getProfit(selected);

            // if (profit > ans) {
            //     System.out.println("profit : " + profit + ", selected : " + Arrays.toString(selected));
            // }

            ans = Math.max(profit, ans);
            return;
        }

        selected[curIdx + 1] = true;
        recur(curIdx + 1, selected);
        selected[curIdx + 1] = false;
        recur(curIdx + 1, selected);
    }

    public static int getProfit(boolean[] selected) {
        boolean[] visited = new boolean[N];
        boolean isPossible = true;
        int profit = 0;

        for (int i = 0; i < N; i++) {
            if (selected[i] == true) {
                // i ~ i + time - 1
                if (i + time[i] - 1 >= N) {
                    isPossible = false;
                    break;
                }

                for (int j = i; j <= i + time[i] - 1; j++) {
                    if (visited[j] == true) {
                        isPossible = false;
                        break;
                    } else {
                        visited[j] = true;
                    }
                }
                profit += price[i];
            }
        }
        return isPossible ? profit : Integer.MIN_VALUE;
    }
}