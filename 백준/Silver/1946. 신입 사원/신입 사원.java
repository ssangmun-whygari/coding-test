import java.util.*;
import java.io.*;

class Pair implements Comparable<Pair> {
    public int x, y;

    Pair(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public int compareTo(Pair other) {
        return Integer.compare(this.x, other.x);
    }

    @Override
    public String toString() {
        return String.format("[x: %d, y: %d]", x, y);
    }
}

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        List<Pair> pairs = new ArrayList<>();

        int tc = Integer.parseInt(br.readLine());
        for (int i = 0; i < tc; i++) {
            int N = Integer.parseInt(br.readLine());
            pairs.clear();

            for (int j = 0; j < N; j++) {
                st = new StringTokenizer(br.readLine());
                int x = Integer.parseInt(st.nextToken());
                int y = Integer.parseInt(st.nextToken());
                pairs.add(new Pair(x, y));
            }

            process(pairs);
        }
    }

    public static void process(List<Pair> pairs) {
        Collections.sort(pairs); // x에 대해 오름차순으로 정렬

        int cnt = 0;
        int min_y = Integer.MAX_VALUE;
        for (Pair pair : pairs) {
            if (pair.y < min_y) {
                // System.out.println(pair);
                cnt++;
                min_y = pair.y;
            }
        }
        System.out.println(cnt);
    }
}
