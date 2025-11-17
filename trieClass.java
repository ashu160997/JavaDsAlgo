public class trieClass {

    //creating a node
    static class Node {
        Node[] children;
        boolean eow;

        Node() {
            children = new Node[26];
            for (int i = 0; i < 26; i++) {
                children[i] = null;
            }
            this.eow = false;
        }
    }


    //creating trie data structure
    static class Trie {
        static Node head = new Node();

        // inserting in trie data structures
        public static void insert(String st) {
            Node node = head;
            for (int i = 0; i < st.length(); i++) {
                int idx = st.charAt(i) - 'a';
                if (node.children[idx] == null) {
                    node.children[idx] = new Node();
                }
                node = node.children[idx];
                if (i == st.length() - 1) {
                    node.eow = true;
                    System.out.println(st + " is inserted successfully");
                }
            }

        }



        // searching a word in a trie data structures
        public static boolean search(String st) {
            Node node = head;
            for (int i = 0; i < st.length(); i++) {
                int idx = st.charAt(i) - 'a';
                if (node.children[idx] == null) {
                    return false;
                }
                node = node.children[idx];
                if (i == st.length() - 1) {
                    if (node.eow == false)
                        return false;
                }
            }
            return true;
        }


        // wordbreakproblem
        public static boolean wordBreakProblem(String st) {
            if (st.length() == 0) {
                return true;
            }

            for (int i = 1; i <= st.length(); i++) {
                String st1 = st.substring(0, i);
                String st2 = st.substring(i);

                if (search(st1) && wordBreakProblem(st2)) {
                    return true;
                }

            }
            return false;

        }

        //startWith problem prefix search
        public static boolean startwith(String st)
        {
            if(st.length()==0)
            {
                return true;
            }
            Node node=head;
            for(int i=0;i<st.length();i++)
            {
                int idx=st.charAt(i)-'a';
                if(node.children[idx]==null)
                {
                    return false;
                }
                node=node.children[idx];
            }
            return true;
        }


        //creating suffix and inserting into a trie
        public static void suffix_insert(String st)
        {
            int n=st.length();
            for(int i=0;i<n;i++)
            {
                String s1=st.substring(i);
                insert(s1);
            }
        }



        //countnode function
        public static int countNode(Node node)
        {
            if(node==null)
            {
                return 0;
            }
            int count=0;
            for(int i=0;i<26;i++)
            {
                if(node.children[i] != null)
                {
                    count = count + countNode(node.children[i]);
                }
            }
            return count+1;

        }



        //countunique substring
        public static int countSubString(String st)
        {
            suffix_insert(st);
            return countNode(head);
        }

        public static String longest_string="";

        //longest word with all prefix
        public static void longestWordwithprefix()
        {
            StringBuilder temp=new StringBuilder("");
            Node node=head;
            longestWordwithprefix_init(node,temp);
            System.out.println(longest_string);
        }

        public static void longestWordwithprefix_init(Node node,StringBuilder st)
        {
            if(node==null)
            {
                return;
            }
            for(int i=0;i<26;i++)
            {
                if(node.children[i] != null && node.children[i].eow==true)
                {
                    
                    char x=(char)(i+'a');
                    System.out.println("for i ----> "+i+" char is---> "+x);

                    st.append(x);
                    System.out.println(st);
                    if(longest_string.length()<st.length())
                    {
                        longest_string=st.toString();
                    }
                    longestWordwithprefix_init(node.children[i], st);
                    st.deleteCharAt(st.length()-1);
                }

            }

            
        }

    }

    public static void main(String args[]) {
        Trie t = new Trie();
        /* 
        String words[] = { "the", "a", "there", "their", "any" };
        for (int i = 0; i < words.length; i++) {
            t.insert(words[i]);
        }

        

        String words2[] = { "i", "like", "sam", "samsung", "mobile", "ice" };
        String keys = "ilikesamsung";
        for (int i = 0; i < words2.length; i++) {
            t.insert(words2[i]);
        }

        String st = "samsung";
        if (t.search(st)) {
            System.out.println(st + " found in trie");
        } else {
            System.out.println(st + " not found in trie");
        }


        String st2 = "ilikesam";
        boolean res = t.wordBreakProblem(st);
        if (res == true) {
            System.out.println(st2 + " can be made");
        } else {
            System.out.println(st2 + " cannot be made");

        }

        String words3[]={"apple","app","mango","man","woman"};
        String prefix="appt";
        for(int i=0;i<words3.length;i++)
        {
            t.insert(words3[i]);
        }
        res=t.startwith(prefix);

        if (res) {
            System.out.println(prefix + " found in trie");
        } else {
            System.out.println(prefix + " not found in trie");
        }
            */
        //int res_sub=t.countSubString("aaa");
        //System.out.println("number of unique substring ----> "+res_sub);

        String words4[]={"a","banana","app","apple","ap","apply","apple"};
        for (int i = 0; i < words4.length; i++) {
            t.insert(words4[i]);
        }
        t.longestWordwithprefix();



    }

}
