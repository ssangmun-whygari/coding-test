import java.io.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        char[] seq = br.readLine().toCharArray();
        int N = seq.length;

        int wnd = 0;
        for (char ch : seq) {
            if (ch == 'a') wnd++;
        }

        int ans = N;
        for (int i = 0; i < N; i++) {
            int cntB = 0;
            for (int j = i; j < i + wnd ; j++) {
                if (seq[ j % N ] == 'b') cntB++;
            }
            ans = Math.min(ans, cntB);
        }

        System.out.print(ans);
    }
}