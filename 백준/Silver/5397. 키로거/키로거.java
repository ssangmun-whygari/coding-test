import java.util.*;

class Node {
    public char value; // '!'일떄는 head를 가리킴
    public Node prev, next;

    Node(char value) {
        this.value = value;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        StringBuilder sb = new StringBuilder();
        int tc = sc.nextInt();
        while (tc-- > 0) {
            String input = sc.next();
            sb.append(process(input));
            sb.append("\n");
        }
        System.out.print(sb.toString());
    }

    public static String process(String input) {
        Node head = new Node('!');
        Node cursor = head;

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (ch == '<') {
                if (cursor == head) continue; // head이면 명령 무시
                cursor = cursor.prev;
            } else if (ch == '>') {
                if (cursor.next == null) continue;
                cursor = cursor.next;
            } else if (ch == '-') {
                if (cursor == head) continue;
                
                cursor.prev.next = cursor.next;
                if (cursor.next != null) {
                    cursor.next.prev = cursor.prev;
                }

                cursor = cursor.prev;

                // cursor.prev = null;
                // cursor.next = null;
            } else {
                Node insert = new Node(ch);
                
                insert.prev = cursor;
                insert.next = cursor.next;

                insert.prev.next = insert;
                if (insert.next != null) {
                    insert.next.prev = insert;
                }

                cursor = insert;
            }
        }
        return makeString(head);
    }

    public static String makeString(Node head) {
        StringBuilder sb = new StringBuilder();
        Node cur = head;
        while (cur != null) {
            if (cur.value != '!') {
                sb.append(cur.value);
            }
            cur = cur.next;
        }
        return sb.toString();
    }
}