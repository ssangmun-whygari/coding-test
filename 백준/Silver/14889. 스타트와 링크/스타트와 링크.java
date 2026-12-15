import java.util.*;
import java.io.*;

public class Main {
    public static int N;
    public static int[][] table;
    public static int minDiff = Integer.MAX_VALUE;
    public static int totalScore = 0;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        N = Integer.parseInt(br.readLine());

        table = new int[N][N];
        StringTokenizer st;
        for (int i = 0; i < N; i++) {
            st = new StringTokenizer(br.readLine());
            for (int j = 0; j < N; j++) {
                int score = Integer.parseInt(st.nextToken());
                table[i][j] = score;
            }
        }

        // 0 ~ N - 1번의 선수 풀을 둘로 나눈다.
        recur(-1, new ArrayList<Integer>());

        System.out.print(minDiff);
    }

    public static void recur(int cur, List<Integer> selected) {
        if (selected.size() == (N / 2)) {
            process(selected);
            return;
        }

        if (cur >= N - 1) {
            return;
        }

        selected.add(cur + 1);
        recur(cur + 1, selected);
        selected.remove(selected.size() - 1);
        recur(cur + 1, selected);
    }

    public static void process(List<Integer> selected) {        
        int x = getScore(selected);

        Set<Integer> set = new HashSet<>(selected);
        List<Integer> alternatives = new ArrayList<>();

        // selected ; [1, 2, 4]
        // 전체 : [0, 1, 2, 3, 4, 5]

        for (int i = 0; i < N; i++) {
            if (!set.contains(i)) {
                alternatives.add(i);
            }
        }

        int y = getScore(alternatives);

        // System.out.println("selected : " + selected);
        // System.out.println("alternatives : " + alternatives);
        // System.out.println("x : " + x + ", y : " + y);
        minDiff = Math.min(minDiff, Math.abs(x - y));
    }

    public static int getScore(List<Integer> selected) {
        int score = 0;
        for (int i = 0; i < selected.size(); i++) {
            for (int j = i + 1; j < selected.size(); j++) {
                int x = selected.get(i);
                int y = selected.get(j);

                score += table[x][y];
                score += table[y][x];
            }
        }
        return score;
    }
}