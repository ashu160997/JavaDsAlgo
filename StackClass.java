public class StackClass {
    public static class Node{
        int data;
        Node next;
        Node(int d)
        {
            this.data=d;
            next=null;
        }
    }
    static class Stack{
        public static Node head = null;

        public boolean isEmpty()
        {
            if(head==null)
            {
                return true;
            }
            return false;
        }


        public void push(int d)
        {
            Node newNode=new Node(d);
            if(head==null)
            {
                head=newNode;
                return;
            }
            newNode.next=head;
            head=newNode;
        }


        public int pop()
        {
            if(head==null)
            {
                return -1;
            }
            int x=head.data;
            head=head.next;

            return x;
        }

        public int peek()
        {
            if(head==null)
            {
                return -1;
            }

            return head.data;
        }

    }


    public static void push_at_bottom(int data,Stack s)
    {
        if(s.isEmpty()==true)
        {
            s.push(data);
            return;
        }
        int x=s.pop();
        push_at_bottom(data,s);
        s.push(x);

    }

    public static void reverse_stack(Stack s)
    {
        if(s.isEmpty()==true)
        {
            return;
        }
        int x=s.pop();
        reverse_stack(s);
        push_at_bottom(x, s);
    }

    public static void main(String args[])
    {
        Stack s=new Stack();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(4);
       
        push_at_bottom(9,s);

        reverse_stack(s);

        while(s.isEmpty()==false)
        {
            System.out.println(s.pop());
        }


    }
}
