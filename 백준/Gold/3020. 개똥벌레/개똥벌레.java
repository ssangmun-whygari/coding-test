import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    public static StringTokenizer st;
    public static void main(String[] args) throws Exception {
        int N = nextInt();
        int H = nextInt();

        int[] arr = new int[N];
        for (int i = 0; i < N; i++) {
            arr[i] = nextInt();
        }

        // oh[x] : x 길이의 석순이 몇개인가?
        int[] oh = new int[H + 1];
        for (int i = 0; i < N; i += 2) {
            oh[arr[i]] += 1;
        }

        // wu[x] : x길이의 종유석이 몇개인가?
        int[] wu = new int[H + 1];
        for (int i = 1; i < N; i += 2) {
            wu[arr[i]] += 1;
        }

        // prefix1[x] : x길이 이하의 석순이 몇개인가?
        int[] prefix1 = new int[H + 1];
        for (int i = 1; i <= H; i++) {
            prefix1[i] = prefix1[i - 1] + oh[i];
        }

        // prefix2[x] : x길이 이하의 종유석이 몇개인가?
        int[] prefix2 = new int[H + 1];
        for (int i = 1; i <= H; i++) {
            prefix2[i] = prefix2[i - 1] + wu[i];
        }

        int min = N;
        int cnt = 0;

        // 벌레가 h 높이로 날면 몇번 종유석이나 석순에 부딫히는가?
        for (int h = 1; h <= H; h++) {
            // h 이상 길이의 종유석이 몇개인가?
            // = 전체 종유석의 개수 - (h - 1) 이하 길이 종유석 개수
            // = prefix1[H] - prefix1[h - 1]

            // 좌표계 변환 : h 높이는 석순 기준으로 H + 1 - h이다.
            // x = H + 1 - h
            // x 이상 길이의 석순은 몇개인가?
            // = prefix2[H] - prefix2[x - 1]
            // = prefix2[H] - prefix2[H - h]

            int incident = prefix1[H] - prefix1[h - 1] + prefix2[H] - prefix2[H - h];
            if (incident < min) {
                min = incident;
                cnt = 1;
            } else if (incident == min) {
                cnt++;
            }
        }

        System.out.println(min + " " + cnt);
    }

    public static int nextInt() throws Exception {
        if (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }
        return Integer.parseInt(st.nextToken());
    }
}