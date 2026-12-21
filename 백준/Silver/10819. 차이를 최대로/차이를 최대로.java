import java.util.*;
import java.io.*;

public class Main {

    public static boolean[] visited;
    public static int N;
    public static int[] arr;
    public static int ans = Integer.MIN_VALUE;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        N = sc.nextInt();
        arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = sc.nextInt();
        }

        visited = new boolean[N];

        permutation(0, new ArrayList<>());

        System.out.print(ans);
    }

    public static void permutation(int cur, List<Integer> selected) {
        if (cur == N) {
            // System.out.println("selected : " + selected);
            ans = Math.max(ans, process(selected));
        }

        for (int i = 0; i < N; i++) {
            if (visited[i]) continue;

            visited[i] = true;
            selected.add(i);
            permutation(cur + 1, selected);
            visited[i] = false;
            selected.remove(selected.size() - 1);
        }
    }

    public static int process(List<Integer> selected) {
        if (arr.length != selected.size()) {
            throw new RuntimeException("selected의 길이가 예상 외");
        }

        int result = 0;
        for (int i = 1; i < N; i++) {
            int idx = selected.get(i);
            int prevIdx = selected.get(i - 1);
            result += Math.abs(arr[prevIdx] - arr[idx]);
        }
        return result;
    }
}