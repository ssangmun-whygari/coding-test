import java.util.*;

public class Main {

    public static boolean[] isMoeum = new boolean[128];
    public static StringBuilder sb = new StringBuilder();
    public static int L;
    public static int C;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        L = sc.nextInt();
        C = sc.nextInt(); // C개의 문자들에서 중복 없이 골라서 L 길이의 문자열을 생성한다.

        char[] moeum = new char[] {'a', 'e', 'i', 'o', 'u'};
        for (char m : moeum)
            isMoeum[m] = true;

        char[] pool = new char[C];
        for (int i = 0; i < C; i++) {
            pool[i] = sc.next().charAt(0);
        }
        Arrays.sort(pool);

        bt(-1, new ArrayList<>(), pool);

        System.out.print(sb.toString());
    }

    public static void bt(int cur, List<Character> selected, char[] pool) {
        if (selected.size() == L) {
            // System.out.println(selected);
            process(selected);
            return;
        }

        for (int i = cur + 1; i < C; i++) {
            selected.add(pool[i]);
            bt(i, selected, pool);
            selected.remove(selected.size() - 1);
        }
    }

    public static void process(List<Character> selected) {
        int moeum = 0;
        int jaeum = 0;
        for (char ch : selected) {
            if (isMoeum[ch] == true) {
                moeum += 1;
            } else {
                jaeum += 1;
            }
        }

        if (moeum >= 1 && jaeum >= 2) {
            for (char ch : selected) {
                sb.append(ch);
            }
            sb.append("\n");
        }
    }
}