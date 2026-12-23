import java.util.*;
import java.io.*;

public class Main {
    public static int N;
    public static int M;
    public static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    public static StringTokenizer st;
    public static String[] mapper = new String[] {"북", "동", "남", "서"};

    public static void main(String[] args) throws Exception {
        N = nextInt();
        M = nextInt();
        int sx = nextInt();
        int sy = nextInt();
        int dir = nextInt(); // 0, 1, 2, 3 : 북, 동, 남, 서
        
        int[][] grid = new int[N][M]; // 1은 벽, 0은 바닥을 나타냄
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < M; j++) {
                grid[i][j] = nextInt();
            }
        }
        boolean[][] cleaned = new boolean[N][M];


        int[] dx = new int[] {-1, 0, 1, 0}; // 북, 동, 남, 서
        int[] dy = new int[] {0, 1, 0, -1}; // 북, 동, 남, 서

        int x = sx;
        int y = sy;
        int moveCnt = 0;
        int cleanCnt = 0;
        while (true) {
            // System.out.println("현재 방향 : " + mapper[dir]);
            if (grid[x][y] == 0 && cleaned[x][y] == false) {
                cleaned[x][y] = true;
                cleanCnt++;
                // System.out.println("x : " + x + ", y : " + y + " 좌표를 청소");
            }

            boolean cleanPossible = false;
            // 반시계 방향으로 회전하면서 청소되지 않은 빈 칸이 있는 지 검사
            for (int i = 0; i < 4; i++) {
                dir = (dir + 4 - 1) % 4;
                // System.out.println("회전함, 현재 방향 : " + mapper[dir]);

                int nx = x + dx[dir];
                int ny = y + dy[dir];

                if (inRange(nx, ny) && grid[nx][ny] == 0 && cleaned[nx][ny] == false) {
                    x = nx; y = ny; moveCnt++; // 한칸 전진
                    cleanPossible = true;
                    // System.out.println("바라보는 방향으로 한 칸 전진, 현재 x : " + x + ", y : " + y);
                    break;
                }
            }

            if (!cleanPossible) {
                // 반회전을 4번 했으므로 방향은 유지되어 있다
                
                // 후진이 가능한가?
                int nx = x + dx[dir ^ 2];
                int ny = y + dy[dir ^ 2];
                if (inRange(nx, ny) && grid[nx][ny] == 0) { // 후진이 가능함
                    // System.out.println("후진하여 x : " + x + ", y : " + y + "로 이동");
                    x = nx; y = ny; moveCnt++;
                } else {
                    break;
                }
            }
        }

        System.out.print(cleanCnt);
    }

    public static int nextInt() throws Exception {
        if (st == null || !st.hasMoreTokens()) {
            st = new StringTokenizer(br.readLine());
        }

        return Integer.parseInt(st.nextToken());
    }

    public static boolean inRange(int x, int y) {
        return x >= 0 && x < N && y >= 0 && y < M;
    }
}
