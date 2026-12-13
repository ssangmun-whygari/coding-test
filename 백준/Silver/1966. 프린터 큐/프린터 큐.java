import java.io.*;
import java.util.*;

class Doc {
    public int pos;
    public int imp;
    Doc(int x, int y) {
        pos = x;
        imp = y;
    }
}

public class Main {

    public static int[] counter;
    public static int highest = 0; // 현재 남아있는 문서 중 가장 높은 중요도

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();
        int tc = Integer.parseInt(br.readLine());


        for (int i = 0; i < tc; i++) {
            st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());

            int target = Integer.parseInt(st.nextToken()); // 몇번쨰 문서를 알고 싶은가?
            // 카운터
            counter = new int[10]; // 중요도는 1 ~ 9
            highest = 0;

            Queue<Doc> queue = new ArrayDeque<>();
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < n; j++) {
                int importance = Integer.parseInt(st.nextToken());
                queue.add(new Doc(j, importance));

                counter[importance] += 1;
                highest = Math.max(highest, importance);
            }
            
            int ans = 0; // 원하는 문서가 몇번째로 인쇄되는가?
            while (!queue.isEmpty()) {
                Doc now = queue.poll();
                if (highest > now.imp) {
                    // 더 중요한 문서도가 내 뒤쪽에 존재한다.
                    queue.add(now);
                } else {
                    // 인쇄 가능
                    ans++;
                    removeDoc(now.imp);
                    if (now.pos == target) {
                        break;
                    }
                }
            }

            sb.append(ans);
            sb.append("\n");
        }

        System.out.print(sb);
    }

    public static void removeDoc(int importance) {
        counter[importance] -= 1;
        if (counter[importance] == 0) {
            // highest의 변경이 필요함
            int h = highest;
            while (h >= 1) {
                h--;
                if (counter[h] > 0) {
                    break;
                }
            }
            highest = h;
        }
    }
}