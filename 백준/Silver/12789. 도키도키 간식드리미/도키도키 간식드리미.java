import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        Queue<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < N; i++) {
            queue.add(sc.nextInt());
        }
        Stack<Integer> stack = new Stack<>();

        int target = 1;
        while (target <= N) {        
            // 스택이나 큐에서 target을 바로 꺼낼 수 있나?
            if (!queue.isEmpty() && queue.peek() == target) {
                queue.poll();
                target++;
                continue;
            } else if (!stack.isEmpty() && stack.peek() == target) {
                stack.pop();
                target++;
            } else if (!queue.isEmpty()) {
                stack.push(queue.poll());
            } else {
                break;
            }
        }

        if (target > N) {
            System.out.println("Nice");
        } else {
            System.out.println("Sad");
        }

    }
}