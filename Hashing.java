import java.util.*;

public class Hashing {

    static class HashMap<K,V>
    {
        private class Node{
            K key;
            V value;
            Node(K key,V value)
            {
                this.key=key;
                this.value=value;
            }
        }
        private int n=0;
        private int N;
        private LinkedList<Node> bucket[];
        HashMap()
        {
            this.N=4;
            this.bucket=new LinkedList[N];
            for(int i=0;i<n;i++)
            {
                bucket[i]=new LinkedList<>();
            }
        }

        public void put(K key,V value)
        {
            int bi=hashFunction(key);
            int di=searchinLL(key,bi);

            if(di==-1)
            {
                Node node=new Node(key,value);
                bucket[bi].add(node);
                n++;
            }
            else{
                Node node=bucket[bi].get(di);
                node.value=value;
            }
            double lambda=(double)n/N;

            if(lambda>2)
            {
                //rehashing
            }
        }
        private int hashFunction(K key)
        {
            int bi=key.hashCode();
            return Math.abs(bi)%N;
        }
        private int searchinLL(K key,int bi)
        {
            LinkedList<Node> ll=bucket[bi];
            for(int i=0;i<ll.size();i++)
            {
                if(ll.get(i).key==key)
                return i;
            }

            return -1;
        }
        public boolean containsKey(K key)
        {
            int bi=hashFunction(key);
            int di=searchinLL(key, bi);
            if(di==-1)
            {
                return false;
            }
            return true;
        }
        //remove function

        public V remove(K key)
        {
            int bi=hashFunction(key);
            int di=searchinLL(key, bi);
            if(di==-1)
            {
                return null;
            }
            else{
                Node node=bucket[bi].remove(di);
                return node.value;
                //n--;
            }         
        }

        //get
        public V get(K key)
        {
            int bi=hashFunction(key);
            int di=searchinLL(key, bi);
            if(di==-1)
            {
                return null;
            }
            else{
                Node node=bucket[bi].get(di);
                return node.value;
            }         
            
        }
        public boolean isEmpty()
        {
            return n==0;
        }

        public ArrayList<V> getKey()
        {
            ArrayList<V> arr=new ArrayList<>();
            for(int i=0;i<bucket.length;i++)
            {
                LinkedList<Node> ll=bucket[i];
                for(int j=0;j<ll.size();i++)
                {
                    arr.add(bucket[i].get(j).value);
                }
            }
            return arr;
        }
    }

    public static void main(String args[])
    {
        HashSet<Integer> set=new HashSet<>();

        set.add(1);
        set.add(2);
        set.add(3);
        set.add(4);
        set.add(1);

        if(set.contains(1))
        {
            System.out.println("It contains 1");
        }
        if(set.contains(10))
        {
            System.out.println("It contains 10");
        }
        else{
            System.out.println("it doesnot contains 10");
        }

        Iterator it=set.iterator();

        while(it.hasNext()==true)
        {
            System.out.println(it.next());
        }

        int arr[]={10,2,-2,-20,10};
        int k=-10;
        HashMap<Integer,Integer> map=new HashMap<>();
        int sum=0;
        int ans=0;
        map.put(0,1);

        for(int j=0;j<arr.length;j++)
        {
            sum = sum +arr[j];
            if(map.containsKey(sum-k))
            {
                ans=ans+map.get(sum-k);
            }

            if(map.containsKey(sum))
            {
                map.put(sum,map.get(sum)+1);
            }
            else{
                map.put(sum,1);
            }

        }
        System.out.println(ans);



    }
    
}
