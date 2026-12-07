import java.io.*;
import java.util.*;

public class Main {
    public static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    public static StringBuilder sb = new StringBuilder();
    public static Set<Character> alphabets = new HashSet<>();
    public static int cnt = 0;

    public static void main(String[] args) throws IOException {
        int n = Integer.parseInt(br.readLine());
        while (n-- > 0) {
            String str = br.readLine();
            str += "X";
            process(str);
        }

        // process("aaabb");
        // process("aaabbaa");
        System.out.print(cnt);
    }

    public static void process(String str) {
        alphabets.clear();

        char lastCh = '\u0000';
        char ch = str.charAt(0);

        boolean result = true;
        int i = 0;
        
        while (i < str.length()) { // i가 유효한 범위가 아니면 탈출한다
            // 다른 문자열을 만날때까지 인덱스를 땡긴다
            while (lastCh == ch && i < str.length()) {
                ch = str.charAt(i);
                i++;                
            }

            // 다른 문자열을 이전에 만난적이 있으면 result = false
            if (alphabets.contains(ch)) {
                result = false;
                break;
            } else {
                alphabets.add(ch);
            }

            lastCh = ch;
        }

        // System.out.println(str + " : " + result);

        if (result == true) {
            cnt++;
        }
    }
}