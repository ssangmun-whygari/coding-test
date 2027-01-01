import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        st = new StringTokenizer(br.readLine());
        int tc = Integer.parseInt(st.nextToken());

        while (tc-- > 0) {
            String str = br.readLine();
            int K = Integer.parseInt(br.readLine());

            // 어떤 문자를 정확히 K개를 포함하는 가장 짧은 연속 문자열의 길이
            int ans1 = Integer.MAX_VALUE;
            for (int offset = 0; offset < 26; offset++) {
                char ch = (char) ('a' + offset);
                int cnt = 0;

                int j = 0;
                for (int i = 0; i < str.length(); i++) {
                    while (j < str.length() && cnt < K) {
                        if (str.charAt(j) == ch) {
                            cnt++;
                        }
                        j++;
                    }

                    if (cnt == K) {
                        ans1 = Math.min(ans1, j - i);
                        // System.out.println("ch : " + ch + ", " + str.substring(i, j));
                    }

                    if (str.charAt(i) == ch) {
                        cnt--;
                    }
                }
            }

            int ans2 = 0;
            for (int offset = 0; offset < 26; offset++) {
                char ch = (char) ('a' + offset);
                int cnt = 0;
                int j = 0;

                for (int i = 0; i < str.length(); i++) {
                    while (j < str.length() && cnt < K) {
                        if (str.charAt(j) == ch) {
                            cnt++;
                        }
                        j++;
                    }

                    if (cnt == K && str.charAt(i) == ch) {
                        ans2 = Math.max(ans2, j - i);
                    }

                    if (str.charAt(i) == ch) { // 사실 검사할 필요 없긴 함
                        cnt--;
                    }
                }
            }

            if (ans1 != Integer.MAX_VALUE) {
                sb.append(ans1 + " " + ans2 + "\n");
            } else {
                sb.append(-1 + "\n");
            }
        }

        System.out.print(sb.toString());
    }
}