import java.util.*;
import java.io.*;

public class Main {
    public static int[] req = new int[128];
    public static char[] base = new char[] {'A', 'C', 'G', 'T'};

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine());
        
        int S = Integer.parseInt(st.nextToken());
        int P = Integer.parseInt(st.nextToken());
        
        char[] seq = br.readLine().toCharArray();

        st = new StringTokenizer(br.readLine());
        for (char ch : base) {
            req[ch] = Integer.parseInt(st.nextToken());
        }

        int cnt = 0;

        int[] mapper = new int[128];
        for (int i = 0; i < P; i++) {
            char ch = seq[i];
            mapper[ch] += 1;
        }
        if (isValid(mapper)) cnt++;

        for (int i = 0; i < S; i++) {
            if (i + P >= S) break;

            char head = seq[i];
            mapper[head] -= 1;
            char tail = seq[i + P];
            mapper[tail] += 1;

            if (isValid(mapper)) cnt++;
        }

        System.out.print(cnt);
    }

    public static boolean isValid(int[] mapper) {
        boolean result = true;
        for (char ch : base) {
            if (mapper[ch] < req[ch]) {
                result = false;
            }
        }
        return result;
    }
}