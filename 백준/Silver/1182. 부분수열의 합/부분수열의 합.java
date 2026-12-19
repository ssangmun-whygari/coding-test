import java.util.*;

public class Main {
    public static int[] arr;
    public static int ans = 0;
    public static int S;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();
        S = sc.nextInt();

        arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }

        boolean[] visited = new boolean[N];
        visited[0] = true;
        recur(0, visited);
        visited[0] = false;
        recur(0, visited);

        System.out.print(ans);
    }

    public static void recur(int cur, boolean[] visited) {
        if (cur == visited.length - 1) {
            if (S == getSum(visited)) {
                ans += 1;
            }
            return;
        }

        visited[cur + 1] = true;
        recur(cur + 1, visited);
        visited[cur + 1] = false;
        recur(cur + 1, visited);
    }

    public static int getSum(boolean[] visited) {
        boolean valid = false;
        int sum = 0;

        for (int i = 0; i < visited.length; i++) {
            if (visited[i] == true) {
                valid = true;
                sum += arr[i];
            }
        }

        return valid ? sum : Integer.MIN_VALUE;
    }
}