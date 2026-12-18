import java.util.*;

public class Main {
    public static int ans = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int M = sc.nextInt();

        // 회전 큐 설정
        Deque<Integer> deque = new ArrayDeque<>();
        for (int i = 1; i <= N; i++) {
            deque.addLast(i);
        }

        Queue<Integer> wanted = new ArrayDeque<>();
        for (int i = 0; i < M; i++) {
            wanted.add(sc.nextInt());
        }

        while (!wanted.isEmpty()) {
            int target = wanted.poll();

            int cnt = 0;
            int lc = 0;
            int rc = 0;
            // 왼쪽으로 회전 시 - removeFirst()로 하나를 뺴고, addLast()로 뒤에 넣는다
            while (cnt != deque.size()) {
                int now = deque.peekFirst();

                if (now == target) {
                    lc = cnt;
                }

                deque.removeFirst();
                deque.addLast(now);
                cnt++;
            }

            // 오른쪽으로 회전 시 - removeLast()로 하나를 빼고, addFirst()로 앞에 넣는다.
            cnt = 0;
            while (cnt != deque.size()) {
                int now = deque.peekFirst();

                if (now == target) {
                    rc = cnt;
                }

                int removed = deque.removeLast();
                deque.addFirst(removed);
                cnt++;
            }

            if (lc < rc) {
                // 왼쪽으로 회전해서 뺸다.
                ans += lc;
                while (lc-- > 0) { // lc만큼 왼쪽으로 회전
                    int now = deque.removeFirst();
                    deque.addLast(now);
                }
                deque.removeFirst();
            } else {
                // 오른쪽으로 회전해서 뺀다.
                ans += rc;
                while (rc-- > 0) { // rc만큼 오른쪽으로 회전
                    int now = deque.removeLast();
                    deque.addFirst(now);
                }
                deque.removeFirst();
            }
        }

        System.out.print(ans);
    }
}