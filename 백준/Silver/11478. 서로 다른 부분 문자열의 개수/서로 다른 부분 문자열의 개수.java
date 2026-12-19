import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        String str = br.readLine();
        int N = str.length();

        Set<String> set = new HashSet<>();

        for (int i = 0; i < N; i++) {
            for (int j = i + 1; j <= N; j++) {
                String substr = str.substring(i, j);
                set.add(substr);
            }
        }

        // System.out.println(set);
        System.out.println(set.size());
    }
}