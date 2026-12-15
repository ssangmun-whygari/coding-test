import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();

        StringBuilder sb = new StringBuilder();
        
        int i = 0;
        while (i < str.length()) {
            if (i < str.length() - 1 && str.charAt(i) == '(' && str.charAt(i + 1) == ')') {
                sb.append('X');
                i += 2;
            } else {
                sb.append(str.charAt(i));
                i++;
            }
        }

        String pipe = sb.toString();
        // System.out.println("pipe : " + pipe);

        int ans = 0;
        Stack<Character> stack = new Stack<>();
        for (int j = 0; j < pipe.length(); j++) {
            char ch = pipe.charAt(j);
            if (ch == '(') {
                stack.push(ch);
            } else if (ch == ')') {
                stack.pop();
                ans += 1;
            } else { // 'X'
                ans += stack.size();
            }
        }

        System.out.print(ans);
    }
}