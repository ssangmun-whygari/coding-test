import java.io.*;

public class Main {
    public static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int tc = Integer.parseInt(br.readLine());
        while (tc-- > 0) {
            int result = process(br.readLine());
            sb.append(result + "\n");
        }
        System.out.print(sb);
    }

    public static int process(String str) {
        int result = 0;

        int i = 0;
        int j = str.length() - 1;

        boolean nungam = false; 

        while (i <= j) {
            char left = str.charAt(i);
            char right = str.charAt(j);

            if (left == right) {
                i++;
                j--;
            } else if (nungam == false && i + 1 < str.length() && str.charAt(i + 1) == str.charAt(j)) {
                    i += 2;
                    j--;
                    result = 1;
                    nungam = true;
            } else {
                result = 2;
                break;
            }
        }
        if (result <= 1) return result;

        nungam = false;
        i = 0;
        j = str.length() - 1;

        while (i <= j) {
            char left = str.charAt(i);
            char right = str.charAt(j);

            if (left == right) {
                i++;
                j--;
            } else if (nungam == false && j - 1 >= 0 && str.charAt(i) == str.charAt(j - 1)) {
                i++;
                j -= 2;
                result = 1;
                nungam = true;
            } else {
                result = 2;
                break;
            }
        }
        return result;
    }
}