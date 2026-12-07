import java.io.*;
import java.util.*;

public class Main {
    public static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    // public static StringTokenizer st;
    public static StringBuilder sb = new StringBuilder();

    public static Stack<Character> stack = new Stack<>();

    public static void main(String[] args) throws IOException {
        int n = Integer.parseInt(br.readLine());
        while (n-- > 0) {
            String str = br.readLine();
            process(str);
        }
        System.out.print(sb);
    }

    public static void process(String str) {
        stack.clear();

        boolean isVPS = true;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == '(') {
                stack.push(ch);
            } else {
                if (stack.isEmpty()) {
                    isVPS = false;
                    break;
                } else {
                    stack.pop();
                }
            }
        }

        if (!stack.isEmpty()) {
            isVPS = false;
        }

        sb.append(isVPS == true ? "YES" : "NO");
        sb.append("\n");
    }
}