import java.io.*;
import java.util.*;

public class Main {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static StringTokenizer st;
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws IOException {
        String str = br.readLine();

        int i = 0;
        int cnt = 0;

        while (i < str.length()) {
            char ch = str.charAt(i);
            boolean captured = false;
            if (ch == 'c') { // c=, c-
                if (i + 1 < str.length()) {
                    char next = str.charAt(i + 1);
                    if (next == '=' || next == '-') {
                        i += 2;
                        captured = true;
                    }
                }
            } else if (ch == 'd') { // dz=, d-
                if (i + 1 < str.length() && i + 2 < str.length()) {
                    char n1 = str.charAt(i + 1);
                    char n2 = str.charAt(i + 2);
                    if (n1 == 'z' && n2 == '=') {
                        i += 3;
                        captured = true;
                    }
                }

                if (!captured && i + 1 < str.length()) {
                    char n1 = str.charAt(i + 1);
                    if (n1 == '-') {
                        i += 2;
                        captured = true;
                    }
                }
            } else if (ch == 'l' || ch == 'n') { // lj, nj
                if (i + 1 < str.length()) {
                    char n1 = str.charAt(i + 1);
                    if (n1 == 'j') {
                        i += 2;
                        captured = true;
                    }
                }
            } else if (ch == 's' || ch == 'z') { // s=, z=
                if (i + 1 < str.length()) {
                    char n1 = str.charAt(i + 1);
                    if (n1 == '=') {
                        i += 2;
                        captured = true;
                    }
                }
            }

            if (!captured) i++;
            cnt++;
        }

        System.out.print(cnt);
    }
}