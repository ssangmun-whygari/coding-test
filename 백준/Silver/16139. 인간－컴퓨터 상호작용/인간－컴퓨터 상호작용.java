import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuilder sb = new StringBuilder();

        String str = br.readLine();
        int N = str.length();

        int[][] prefix = new int[N + 1][26];

        for (int i = 1; i <= N; i++) {
            int idx = str.charAt(i - 1) - 'a';

            for (int j = 0; j < 26; j++) {
                if (j == idx) {
                    prefix[i][idx] = prefix[i - 1][idx] + 1;        
                } else {
                    prefix[i][j] = prefix[i - 1][j];
                }
            }
        }

        int q = Integer.parseInt(br.readLine());
        while (q-- > 0) {
            st = new StringTokenizer(br.readLine());
            char ch = st.nextToken().charAt(0);
            int start = Integer.parseInt(st.nextToken()) + 1;
            int end = Integer.parseInt(st.nextToken()) + 1;

            int idx = ch - 'a';
            int ans = prefix[end][idx] - prefix[start - 1][idx];

            sb.append(ans + "\n");
        }

        System.out.print(sb);
    }
}