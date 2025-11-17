import java.util.*;

public class QueueClass {

    static class queue{
        int arr[];
        int rear=-1;
        int size;
        queue(int d)
        {
            arr=new int[d];
            this.size=d;
        }

        public  boolean isEmpty()
        {
            return rear==-1;
        }

        public void add(int data)
        {
            if(rear==size-1)
            {
                System.out.println("queue is full");
                return;
            }
            rear++;
            arr[rear]=data;
        }
        public int remove()
        {
            if(isEmpty())
            {
                System.out.println("queue is empty");
                return -1;
            }

            int x=arr[0];
            for(int i=0;i<rear;i++)
            {
                arr[i]=arr[i+1];
            }
            rear--;
            return x;
        }

        public int peek()
        {
            if(isEmpty())
            {
                System.out.println("queue is empty");
                return -1;
            }
            int x=arr[0];
            return x;
        }
    }


    public static class circularqueue
    {
        public int arr[];
        int size;
        int front=-1;
        int rear=-1;

        circularqueue(int n)
        {
            arr=new int[n];
            this.size=n;
        }

        boolean isEmpty()
        {
            if(front==-1 && rear==-1)
            {
                return true;
            }
            return false;
        }
        boolean isFull() 
        {
            return (rear+1)%size==front;
        }

        void add(int data)
        {
            if(isFull())
            {
                System.out.println("queue is full");
                return;
            }
            if(front==-1)
            {
                front=0;
            }
            rear=(rear+1)%size;
            arr[rear]=data;
        }
        int remove()
        {
            if(isEmpty())
            {
                System.out.println("queue is empty");
                return -1;
            }

            int res=arr[front];
            
            if(front==rear)
            {
                front=rear=-1;
            }
            else{
            front=(front+1)%size;
            }
            return res;
        }

        //peek
        int peek()
        {
            if(isEmpty())
            {
                System.out.println("queue is empty");
                return -1;
            }

            return arr[front];
        }
    }

    static class Node{
        int data;
        Node next;
        Node(int d)
        {
            this.data=d;
            next=null;
        }
    }

    static class queue_ll
    {
        Node head=null;
        Node tail=null;

        boolean isEmpty()
        {
            if(head==null && tail==null)
            {
                return true;
            }
            return false;
        }

        void add(int d)
        {
            Node newNode=new Node(d);
            if(head==null)
            {
                head=newNode;
                tail=newNode;
                return;
            }
            tail.next=newNode;
            tail=newNode;
        }

        int remove()
        {
            if(isEmpty())
            {
                System.out.println("queue is empty");
                return -1;
            }
            int x=head.data;

            if(head==tail)
            {
                head=null;
                tail=null;
            }
            else{
                head=head.next;
            }
            return x;
        }


    }


    static class queue_stack
    {
        Stack<Integer> s1=new Stack<>();
        Stack<Integer> s2=new Stack<>();

        boolean isEmpty()
        {
            if(s1.empty()==true)
            {
                return true;
            }
            return false;
        }
        void add(int data)
        {
            while(s1.empty()==false)
            {
                s2.push(s1.pop());
            }
            s1.push(data);
            while(s2.empty()==false)
            {
                s1.push(s2.pop());
            }

        }
        int remove()
        {
            if(s1.isEmpty()==false)
            {
                System.out.println("queue is empty");
                return -1;
            }
            return s1.pop();
        }


    }


    public static void main(String args[])
    {
        queue_stack q=new queue_stack();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);


        while(q.isEmpty()==false)
        {
            System.out.println(q.remove());
        }
    }
    
}
