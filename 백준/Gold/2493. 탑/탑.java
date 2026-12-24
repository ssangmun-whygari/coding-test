import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int N = Integer.parseInt(br.readLine());

        int[] arr = new int[N];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        Stack<Integer> stack = new Stack<>();
        StringBuilder sb = new StringBuilder("0 ");
        stack.add(0); // 스택에는 인덱스를 저장(0-based)

        for (int i = 1; i < N; i++) {
            if (!stack.isEmpty()) {
                if (arr[stack.peek()] >= arr[i]) {
                    int idx = stack.peek();
                    sb.append(idx + 1); // 1-based로 변환
                    sb.append(" ");

                    stack.push(i);
                } else {
                    while (!stack.isEmpty() && arr[stack.peek()] < arr[i] ) {
                        stack.pop();
                    }

                    // 루프 탍출시
                    // stack.peek() >= arr[i] 이거나, stack이 비게 된다.
                    if (!stack.isEmpty() && arr[stack.peek()] >= arr[i]) {
                        sb.append(stack.peek() + 1);
                        sb.append(" ");
                        
                        stack.push(i);
                    } else {
                        sb.append(0);
                        sb.append(" ");

                        stack.push(i);
                    }
                }
            } else {
                throw new RuntimeException("예상 외");
            }
        }

        System.out.print(sb.toString());
    }
}
