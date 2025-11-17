
public class LL {

    Node head;

    public class Node {
        String data;
        Node next;

        Node(String d) {
            this.data = d;
            this.next = null;
        }
    }

    public void addFirst(String str) {
        Node newNode = new Node(str);

        if (head == null) {
            head = newNode;
            return;
        }

        newNode.next = head;
        head = newNode;
    }

    public void addLast(String str) {
        Node newNode = new Node(str);

        if (head == null) {
            head = newNode;
            return;
        }

        Node curr = head;

        while (curr.next != null) {
            curr = curr.next;
        }
        curr.next = newNode;

    }

    public void printList(Node node) {
        Node curr = node;

        while (curr != null) {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        }
        System.out.println("NULL");
    }

    public void deleteFirst() {
        if (head == null) {
            return;
        }
        head = head.next;
    }

    public void deletelast() {
        if (head == null) {
            return;
        }
        if (head.next == null) {
            head = null;
            return;
        }
        Node prev = head;
        Node curr = head.next;

        while (curr.next != null) {
            prev = prev.next;
            curr = curr.next;
        }
        prev.next = null;
    }

    public int size() {
        int count = 0;
        Node curr = head;
        while (curr != null) {
            count++;
            curr = curr.next;
        }
        return count;
    }

    public Node reverseList_itr(Node head) {
        if (head == null || head.next == null) {
            return head;
        }
        Node prev = head;
        Node curr = head.next;

        while (curr != null) {
            Node nex = curr.next;

            curr.next = prev;

            prev = curr;
            curr = nex;
        }
        head.next = null;
        head = prev;

        return head;
    }

    public void delete_from_last(int n) {
        if (head == null) {
            return;
        }
        int x = this.size() - n;
        Node prev = null;
        Node curr = head;
        while (x-- > 0 && curr != null) {
            prev = curr;
            curr = curr.next;
        }
        // System.out.println("data at "+n+" from last --> "+curr->data);
        prev.next = prev.next.next;
        // curr.next=null;

    }

    public Node findMiddle(Node node) {
        if (node == null) {
            return null;
        }
        Node prev = node;
        Node curr = node;

        while (curr.next != null && curr.next.next != null) {
            prev = prev.next;
            curr = curr.next.next;
        }
        return prev;
    }

    public boolean IsPalindrome(Node node) {
        if (node == null || node.next == null) {
            System.out.println("node is null or node.next is null");
            return true;
        }

        Node middle = findMiddle(node);
        System.out.println("middle data is " + middle.data);
        System.out.println("middle data is " + middle.next.data);

        Node second = reverseList_itr(middle.next);

        printList(second);

        while (second != null) {
            if (node.data != second.data) {
                return false;
            }
            node = node.next;
            second = second.next;
        }
        return true;

    }

    public boolean isLoop(Node node) {
        if (node == null) {
            return false;
        }

        Node hare = node;
        Node turt = node;
        while (hare != null && hare.next != null) {
            hare = hare.next.next;
            turt = turt.next;

            if (hare == turt) {
                return true;
            }
        }
        return false;

    }

    public static void main(String args[]) {
        LL list = new LL();
        list.addFirst("Ashutosh");
        list.addLast("kumar");
        list.addLast("Ashutosh");
        // list.printList();
        // System.out.println(list.size());
        // list.reverseList_itr(list.head);
        // list.printList();
        // list.delete_from_last(2);
        list.printList(list.head);

        boolean res = list.IsPalindrome(list.head);

        if (res == true) {
            System.out.println("Yes it is a palindrome");
        } else {
            System.out.println("No it is not a palindrome");
        }
        boolean res1 = list.isLoop(list.head);

        if (res1 == true) {
            System.out.println("Yes it has a loop");
        } else {
            System.out.println("No it has not a loop");
        }

    }

}
