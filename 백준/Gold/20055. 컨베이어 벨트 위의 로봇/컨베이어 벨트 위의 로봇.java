import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static StringTokenizer st;

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        st = new StringTokenizer(br.readLine());
        int N = Integer.parseInt(st.nextToken());
        int K = Integer.parseInt(st.nextToken());

        st = new StringTokenizer(br.readLine());
        int[] arr = new int[2*N]; // 내구도
        for (int i = 0; i < 2*N; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        int start = 0; // start부터 N개의 자리가 컨베이어 벨트의 윗자리
        boolean[] robots = new boolean[N];
        int stage = 1;

        while (true) { 
            // 벨트의 회전
            start = (start > 0) ? start - 1 : (2*N - 1);
            for (int i = N - 2; i >= 0; i--) {
                // robots[i], robots[i - 1]
                if (robots[i] == true) {
                    robots[i + 1] = true;
                    robots[i] = false;
                }
            }
            // 로봇이 내리는 위치에 도달하면 즉시 내린다
            if (robots[N - 1] == true) robots[N - 1] = false;
        
            // 로봇의 이동
            for (int i = N - 2; i >= 0; i--) { // 끝에서 2번째
                // (start + i) % 2 * N
                if (robots[i] == true && robots[i + 1] == false && arr[(start + i + 1) % (2 * N)] > 0) {
                    arr[(start + i + 1) % (2 * N)] -= 1; // 내구도 감소
                    robots[i + 1] = true;
                    robots[i] = false;
                }
            }
            // 로봇이 내리는 위치에 도달하면 즉시 내린다
            if (robots[N - 1] == true) robots[N - 1] = false;

            // 올리는 위치에 로봇 올리기
            if (arr[(start) % (2 * N)] > 0) {
                arr[(start) % (2 * N)] -= 1;
                robots[0] = true;
            }

            // 내구도가 0인 칸의 개수 세기
            int cnt = 0;
            for (int i = 0; i < 2 * N; i++) {
                if (arr[i] == 0) cnt++;
            }
            if (cnt >= K) {
                break; // 루프 탈출
            } else {
                stage++;
            }
        }

        System.out.print(stage);
    }
}