import java.util.*;

public class Main {

    public static List<Integer> list;
    public static int N;
    public static int M;
    public static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        N = sc.nextInt();
        M = sc.nextInt();

        
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < N; i++)
            set.add(sc.nextInt());

        list = new ArrayList<>(set);
        Collections.sort(list);

        bt(new ArrayList<>());

        System.out.print(sb);
    }

    public static void bt(List<Integer> selected) {
        if (selected.size() == M) {
            for (int num : selected) {
                sb.append(num);
                sb.append(" ");
            }
            sb.append("\n");
            return;
        }

        for (int i = 0; i < list.size(); i++) {
            selected.add(list.get(i));
            bt(selected);
            selected.remove(selected.size() - 1);
        }
    }
}