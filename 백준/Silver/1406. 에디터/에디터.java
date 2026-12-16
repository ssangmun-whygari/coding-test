import java.io.*;
import java.util.StringTokenizer;

class Node {
    public Character value;
    public Node prev;
    public Node next;

    public Node(Character ch) {
        this.value = ch;
    }
}


public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        String str = br.readLine();

        Node head = new Node(null);
        Node cursor = head;
        for (int i = 0; i < str.length(); i++) {
            Node node = new Node(Character.valueOf(str.charAt(i)));

            node.prev = cursor;
            cursor.next = node;

            cursor = node;
        }

        int cmdNum = Integer.parseInt(br.readLine());
        StringTokenizer st;
        for (int i = 0; i < cmdNum; i++) {
            st = new StringTokenizer(br.readLine());
            char cmd = st.nextToken().charAt(0);
            if (cmd == 'L') {
                if (cursor == head) continue;
                cursor = cursor.prev;
            } else if (cmd == 'D') {
                if (cursor.next == null) continue;
                cursor = cursor.next;
            } else if (cmd == 'B') {
                if (cursor == head) continue;
                
                // 커서 왼쪽에 있는 걸 삭제
                if (cursor.next != null) {
                    Node x = cursor.prev;
                    Node y = cursor.next;

                    cursor.prev = null;
                    cursor.next = null;

                    x.next = y;
                    y.prev = x;

                    cursor = x; // 커서를 왼쪽으로 옮김
                } else {
                    Node x = cursor.prev;

                    cursor.prev = null;
                    x.next = null;

                    cursor = x; // 커서를 왼쪽으로 옮김
                }
            } else if (cmd == 'P') {
                char ch = st.nextToken().charAt(0);

                Node insert = new Node(ch);
                Node y = cursor.next;

                cursor.next = insert;
                if (y != null) {
                    y.prev = insert;
                }
                
                insert.prev = cursor;
                insert.next = y;

                cursor = insert;
            }
        }

        StringBuilder sb = new StringBuilder();

        Node cur = head;
        while (cur != null) {
            if (cur.value != null) {
                sb.append(cur.value);
            }

            cur = cur.next;
        }

        System.out.print(sb.toString());
    }
}