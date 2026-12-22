import java.util.*;

class Pair {
    public int x, y;
    Pair(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return "[x:" + x + ",y:" + y + "]";
    }
}

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        List[] list = new ArrayList[N + 1];
        for (int i = 1; i <= N; i++) {
            list[i] = new ArrayList<Pair>();
        }
        list[1].add(new Pair(1, 3));

        int[] map1 = new int[] {-1, 1, 3, 2}; // 2와 3을 교체
        int[] map2 = new int[] {-1, 2, 1, 3}; // 1과 2를 교체

        for (int i = 2; i <= N; i++) {
            for (int j = 0; j < list[i - 1].size(); j++) {
                Pair pair = (Pair) list[i - 1].get(j);
                list[i].add(new Pair(map1[pair.x], map1[pair.y]));
            }
            list[i].add(new Pair(1, 3));
            for (int j = 0; j < list[i - 1].size(); j++) {
                Pair pair = (Pair) list[i - 1].get(j);
                list[i].add(new Pair(map2[pair.x], map2[pair.y]));
            }
        }

        // System.out.println("list[3] : " + list[3]);
        StringBuilder sb = new StringBuilder();
        sb.append(list[N].size() + "\n");
        for (int i = 0; i < list[N].size(); i++) {
            Pair pair = (Pair) list[N].get(i);
            sb.append(pair.x + " " + pair.y + "\n");
        }
        System.out.print(sb.toString());
    }
}