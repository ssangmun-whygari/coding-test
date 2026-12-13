import java.util.*;
import java.io.*;

public class Main {
    public static int n;
    public static int[] arr;
    public static int min = Integer.MAX_VALUE;
    public static int max = Integer.MIN_VALUE;
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        n = Integer.parseInt(br.readLine());
        arr = new int[n];

        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int[] pmmd = new int[4];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < 4; i++) {
            pmmd[i] = Integer.parseInt(st.nextToken());
        }

        recur(pmmd, new ArrayList<Integer>());

        System.out.println(max);
        System.out.println(min);
    }

    public static void recur(int[] pmmd, List<Integer> ops) {
        if (ops.size() == n - 1) {
            int result = getResult(ops);
            min = Math.min(result, min);
            max = Math.max(result, max);
        }

        for (int i = 0; i < 4; i++) {
            if (pmmd[i] > 0) {
                ops.add(i);
                pmmd[i] -= 1;

                recur(pmmd, ops);

                ops.remove(ops.size() - 1);
                pmmd[i] += 1;
            }
        }


    }

    public static int getResult(List<Integer> ops) {
        int result = arr[0];

        for (int i = 0; i < n - 1; i++) {
            int op = ops.get(i);
            if (op == 0) {
                result += arr[i + 1];
            } else if (op == 1) {
                result -= arr[i + 1];
            } else if (op == 2) {
                result *= arr[i + 1];
            } else if (op == 3) {
                result /= arr[i + 1];
            }
        }

        return result;
    }

}