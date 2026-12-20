import java.io.*;
import java.util.*;

class Balloon {
    public int value;
    public int cmd;
    public Balloon(int _value, int _cmd) {
        value = _value;
        cmd = _cmd;
    }
}

public class Main {
    public static int[] ans;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int N = Integer.parseInt(br.readLine());
        List<Integer> ans = new ArrayList<>();
        
        StringTokenizer st = new StringTokenizer(br.readLine());
        Deque<Balloon> deque = new ArrayDeque<>();
        for (int i = 1; i <= N; i++) {
            int cmd = Integer.parseInt(st.nextToken());
            deque.add(new Balloon(i, cmd));
        }

        int move = deque.peekFirst().cmd;
        Boolean atFirst = true;
        
        while (!deque.isEmpty()) {

            if (move > 0) {
                for (int i = 0; i < move; i++) {
                    if (i == 0) {
                        Balloon removed = (atFirst) ? deque.pollFirst() : deque.pollLast();
                        ans.add(removed.value);
                    } else if (!deque.isEmpty()) {
                        deque.addLast(deque.pollFirst());
                    }
                    atFirst = true;
                }
            } else {
                for (int i = 0; i < -move; i++) {
                    if (i == 0) {
                        Balloon removed = (atFirst) ? deque.pollFirst() : deque.pollLast();
                        ans.add(removed.value);
                    } else if (!deque.isEmpty()) {
                        deque.addFirst(deque.pollLast());
                    }
                    atFirst = false;
                }
            }

            if (deque.isEmpty()) break;

            move = (atFirst) ? deque.peekFirst().cmd : deque.peekLast().cmd;
        }

        StringBuilder sb = new StringBuilder();
        for (int b : ans) {
            sb.append(b + " ");
        }
        System.out.print(sb);
    }
}