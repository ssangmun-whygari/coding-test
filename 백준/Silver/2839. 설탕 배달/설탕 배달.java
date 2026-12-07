import java.io.*;
import java.util.*;

public class Main {
    public static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    // public static StringTokenizer st;
    // public static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        int n = Integer.parseInt(br.readLine());
        // System.out.println("n : " + n);

        // 3 <= n <= 5000
        // 2번까지만 5를 빼보면 될 듯?

        int ans = Integer.MAX_VALUE;

        int a = n / 5;
        int b = n - (a * 5);

        if (b % 3 == 0) {
            ans = Math.min(a + b / 3, ans);
            System.out.print(ans);
            System.exit(0);
        }

        a -= 1;
        b += 5;
        if (a >= 0 && b % 3 == 0) {
            ans = Math.min(a + b / 3, ans);
            System.out.print(ans);
            System.exit(0);
        }

        a -= 1;
        b += 5;
        if (a >= 0 && b % 3 == 0) {
            ans = Math.min(a + b / 3, ans);
            System.out.print(ans);
            System.exit(0);
        }

        System.out.print(-1);
    }
}