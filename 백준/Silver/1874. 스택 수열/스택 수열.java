import java.io.*;
import java.util.*;

public class Main {
    public static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());

        int[] arr = new int[n];
        int[] sorted = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(br.readLine());
            sorted[i] = arr[i];
        }
        Arrays.sort(sorted);

        Stack<Integer> stack = new Stack<>();
        int i = 0; // 출력하고 싶은 숫자의 인덱스, arr의 인덱스
        int j = 0; // 지금까지 넣은 적이 있는 최고로 높은 숫자의 인덱스, sorted의 인덱스
        stack.push(sorted[j]);
        sb.append("+\n");
        boolean isPossible = true;

        while (i < arr.length) {
            if (!stack.isEmpty() && stack.peek() == arr[i]) {
                stack.pop();
                sb.append("-\n");
                i++;
                continue;
            } else { // stack.isEmpty() || stack.peek() != arr[i]
                if (sorted[j] >= arr[i]) { // stack에 더 넣는다고 해결할 수 없음
                    isPossible = false;
                    break;
                } else {

                    while (j < arr.length && sorted[j] != arr[i]) {
                        j++;
                        stack.push(sorted[j]);
                        sb.append("+\n");
                    }

                    if (sorted[j] != arr[i]) {
                        isPossible = false;
                        break;
                    } else {
                        continue;
                    }
                }
            }
        }

        if (isPossible == true) {
            System.out.print(sb.toString());
        } else {
            System.out.print("NO");
        }

    }
}