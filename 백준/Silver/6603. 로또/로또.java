import java.util.*;
import java.io.*;

public class Main {
    public static int SELECT_NUM = 6;
    public static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        while (true) {
            st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());

            if (n == 0) break;

            int[] numbers = new int[n];
            for (int i = 0; i < n; i++) {
                numbers[i] = Integer.parseInt(st.nextToken());
            }

            bt(0, numbers, new ArrayList<Integer>());
            sb.append('\n');
        }

        sb.deleteCharAt(sb.length() - 1);
        System.out.print(sb.toString());
    }

    public static void bt(int cur, int[] numbers, List<Integer> selected) {
        if (selected.size() == SELECT_NUM) {
            // System.out.println("selected : " + selected);
            for (int s : selected) {
                // sb.append(s + ' ');
                sb.append(s + " ");
            }
            sb.append('\n');
            return;
        }

        for (int i = cur; i < numbers.length; i++) {
            selected.add(numbers[i]);
            bt(i + 1, numbers, selected);
            selected.remove(selected.size() - 1);
        }
    }
}