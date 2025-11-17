import java.util.*;

//import javax.swing.plaf.synth.SynthTextAreaUI;

public class graphClass {
    public static class Edge {
        int src;
        int dest;
        int weight;

        Edge(int s, int d, int w) {
            this.src = s;
            this.dest = d;
            this.weight = w;
        }

        Edge(int s, int d) {
            this.src = s;
            this.dest = d;
            this.weight = 0;
        }
    }

    public static class Graph {
        public static int N;
        public static LinkedList<Edge> edge[];
        public static LinkedList<Edge> edge_t[];

        Graph(int n) {
            this.N = n;
            edge = new LinkedList[N];
            edge_t = new LinkedList[N];

            for (int i = 0; i < N; i++) {
                edge[i] = new LinkedList<>();
                edge_t[i] = new LinkedList<>();

            }
        }

        // adding edges in the graph
        public static void add_edge_directed(int src, int dest, int wt) {
            edge[src].add(new Edge(src, dest, wt));
        }

        public static void add_edge_directed(int src, int dest) {
            edge[src].add(new Edge(src, dest));
        }

        public static void add_edge_undirected(int src, int dest, int wt) {
            edge[src].add(new Edge(src, dest, wt));
            edge[dest].add(new Edge(dest, src, wt));

        }

        public static void add_edge_undirected(int src, int dest) {
            edge[src].add(new Edge(src, dest));
            edge[dest].add(new Edge(dest, src));
        }

        public static void print() {
            System.out.println("going to print the graph with vertices--->" + N);

            for (int i = 0; i < N; i++) {
                LinkedList<Edge> ll = edge[i];
                for (int k = 0; k < ll.size(); k++) {
                    System.out.println("sorce-->" + ll.get(k).src + " to destination--> " + ll.get(k).dest
                            + " with weight " + ll.get(k).weight);
                }
            }
        }

        // BFS for graph
        public static void BFS() {
            boolean[] visited = new boolean[N];
            for (int i = 0; i < N; i++) {
                visited[i] = false;
            }
            Queue<Integer> q = new LinkedList<>();
            q.add(0);

            while (q.isEmpty() == false) {
                int x = q.poll();
                visited[x] = true;
                System.out.print(x + "--->");
                LinkedList<Edge> ll = edge[x];
                for (int i = 0; i < ll.size(); i++) {
                    if (visited[ll.get(i).dest] == false) {
                        q.add(ll.get(i).dest);
                    }
                }

            }
            System.out.println();
        }

        // DFS of a graph
        public static void DFS() {
            boolean[] visited = new boolean[N];
            for (int i = 0; i < N; i++) {
                visited[i] = false;
            }
            DFSRec(0, visited);
        }

        public static void DFSRec(int n, boolean visited[]) {
            visited[n] = true;
            System.out.print(n + "---->");
            LinkedList<Edge> ll = edge[n];

            for (int i = 0; i < ll.size(); i++) {
                int x = ll.get(i).dest;
                if (visited[x] == false) {
                    DFSRec(x, visited);
                }
            }

        }

        public static void DFSRec_transpose(int n, Boolean visited[]) {
            visited[n] = true;
            System.out.print(n + "-");
            LinkedList<Edge> ll = edge_t[n];

            for (int i = 0; i < ll.size(); i++) {
                int x = ll.get(i).dest;
                if (visited[x] == false) {
                    DFSRec_transpose(x, visited);
                }
            }

        }

        ///////////// print all path from src to target
        public static void printAllPath(int src, int dest) {
            boolean visited[] = new boolean[N];
            for (int i = 0; i < N; i++) {
                visited[i] = false;
            }
            String path = Integer.toString(src);
            printAllPathRec(src, dest, visited, path);
        }

        public static void printAllPathRec(int src, int dest, boolean[] visited, String path) {
            if (src == dest) {
                System.out.println(path);
            }

            LinkedList<Edge> ll = edge[src];
            for (int i = 0; i < ll.size(); i++) {
                Edge e = ll.get(i);
                if (visited[e.dest] == false) {
                    visited[src] = true;
                    printAllPathRec(e.dest, dest, visited, path + e.dest);
                    visited[src] = false;
                }
            }

        }

        public static boolean cycleInUndirected() {
            boolean visited[] = new boolean[N];
            boolean rec_stack[] = new boolean[N];

            for (int i = 0; i < N; i++) {
                visited[i] = false;
                rec_stack[i] = false;
            }
            for (int i = 0; i < N; i++) {
                boolean res = cycleInUndirectedRec(i, visited, rec_stack);
                return true;
            }

            return false;

        }

        public static boolean cycleInUndirectedRec(int u, boolean visited[], boolean rec_stack[]) {
            visited[u] = true;

            rec_stack[u] = true;
            LinkedList<Edge> ll = edge[u];
            for (int i = 0; i < ll.size(); i++) {
                int v = ll.get(i).dest;
                if (rec_stack[v] == true) {
                    return true;
                } else if (visited[v] == false) {

                    cycleInUndirectedRec(v, visited, rec_stack);

                }

            }
            rec_stack[u] = false;
            return false;

        }

        /////////// topological sort //////////////////// only for directed acyclic
        /// graph /////////////
        public static void topological_sort() {
            Stack<Integer> st = new Stack<>();
            Boolean[] visited = new Boolean[N];
            for (int i = 0; i < N; i++) {
                visited[i] = false;
            }
            for (int i = 0; i < N; i++) {
                if (visited[i] == false) {
                    topological_sort_Rec(i, visited, st);

                }
            }
            while (st.empty() == false) {
                int x = st.pop();
                System.out.println(x);
            }
        }

        public static void topological_sort_Rec(int src, Boolean visited[], Stack<Integer> st) {
            visited[src] = true;

            LinkedList<Edge> ll = edge[src];
            for (int i = 0; i < ll.size(); i++) {
                int dt = ll.get(i).dest;
                if (visited[dt] == false) {
                    topological_sort_Rec(dt, visited, st);
                }
            }
            st.push(src);
        }

        //////// cycle in undirected graph\\\\\\\\\\\\\\\\\\\\\\\
        public static Boolean IsCycleUg() {
            Boolean visited[] = new Boolean[N];
            int parent[] = new int[N];
            for (int i = 0; i < N; i++) {
                visited[i] = false;
                parent[i] = -1;
            }
            for (int i = 0; i < N; i++) {
                if (visited[i] == false) {
                    if (IsCycleUg_Rec(0, visited, parent))
                        return true;
                }
            }
            return false;
        }

        public static boolean IsCycleUg_Rec(int src, Boolean visited[], int parent[]) {
            visited[src] = true;
            LinkedList<Edge> ll = edge[src];

            for (int i = 0; i < ll.size(); i++) {
                int dt = ll.get(i).dest;
                if (visited[dt] == true && parent[dt] != parent[src]) {
                    return true;
                } else if (visited[dt] == false) {
                    parent[dt] = src;
                    if (IsCycleUg_Rec(dt, visited, parent))
                        return true;
                }
            }
            return false;
        }

        ////////// dijkstra algorithm for shortest path ///////////////
        public static class pair {
            int node;
            int dist;

            pair(int n, int d) {
                this.node = n;
                this.dist = d;
            }

        }

        public static void dijkstra(int src) {
            PriorityQueue<pair> pq = new PriorityQueue<>((x, y) -> x.dist - y.dist);
            Boolean visited[] = new Boolean[N];
            int dist_d[] = new int[N];
            for (int i = 0; i < N; i++) {
                visited[i] = false;
                dist_d[i] = Integer.MAX_VALUE;
            }
            pq.add(new pair(src, 0));
            dist_d[src] = 0;
            while (pq.isEmpty() == false) {
                pair p = pq.poll();
                int s = p.node;
                int dst = p.dist;
                if (visited[s] == false) {
                    visited[s] = true;
                    LinkedList<Edge> ll = edge[s];
                    for (int i = 0; i < ll.size(); i++) {
                        int d = ll.get(i).dest;

                        if (dist_d[d] > dist_d[s] + ll.get(i).weight) {
                            dist_d[d] = dist_d[s] + ll.get(i).weight;
                            pq.add(new pair(d, dist_d[d]));
                        }
                    }

                }

            }
            for (int i = 0; i < N; i++) {
                System.out.println(dist_d[i]);
            }

        }

        /////////////// BellmanFord Algorithm /////////////////////

        public static void BellmanFord(int src) {
            int dist[] = new int[N];
            for (int i = 0; i < N; i++) {
                dist[i] = Integer.MAX_VALUE;
            }

            dist[src] = 0;

            for (int k = 0; k < N; k++) {
                for (int i = 0; i < N; i++) {
                    LinkedList<Edge> ll = edge[i];
                    for (int j = 0; j < ll.size(); j++) {
                        Edge ed = ll.get(j);
                        int s = ed.src;
                        int d = ed.dest;
                        int dt = ed.dest;
                        if (dist[s] != Integer.MAX_VALUE && dist[s] + dt < dist[d]) {
                            dist[d] = dist[s] + dt;
                        }
                    }
                }
            }
            for (int i = 0; i < N; i++) {
                System.out.println(dist[i]);
            }

        }

        ////////////// prims minimum spanning tree /////////////////////
        public static void prim_MST() {

            int key[] = new int[N];
            Boolean visited[] = new Boolean[N];
            int parent[] = new int[N];
            for (int i = 0; i < N; i++) {
                key[i] = Integer.MAX_VALUE;
                parent[i] = -1;
                visited[i] = false;
            }
            key[0] = 0;
            for (int i = 0; i < N - 1; i++) {
                int x = mstKey(visited, key);
                System.out.print("value of x--->" + x);
                visited[x] = true;

                LinkedList<Edge> ll = edge[x];
                for (int j = 0; j < ll.size(); j++) {
                    Edge ed = ll.get(j);

                    int d = ed.dest;
                    int dt = ed.weight;
                    // System.out.print(" value of d--->" + d + " value of dt---> " + dt);
                    if (visited[d] == false && key[d] > dt) {
                        key[d] = dt;
                        parent[d] = x;
                        // System.out.println(" parent of d--->" + x + " key at d---> " + dt);
                    }

                }

            }
            for (int i = 0; i < N; i++) {
                System.out.println("for -->" + i + "parent-->" + parent[i] + " key---> " + key[i]);
            }
            // printMST(parent);

        }

        public static int mstKey(Boolean[] visited, int key[]) {
            int x = -1;
            int x_val = Integer.MAX_VALUE;

            for (int i = 0; i < N; i++) {
                if (visited[i] == false && key[i] < x_val) {
                    x = i;
                    x_val = key[i];
                }

            }
            return x;

        }

        public static void printMST(int[] parent) {
            System.out.println("nodes\tweight");
            for (int i = 1; i < N; i++) {
                System.out.println(parent[i] + "--->" + i + "\t" + edge[parent[i]].get(i).weight);
            }
        }

        ///// kosaraju algorithm for strongly connected component\\\\\\\\\\\\\\\\\\\\\\
        public static void kosarajuAlgo() {
            Stack<Integer> st = new Stack<>();
            Boolean[] visited = new Boolean[N];
            for (int i = 0; i < N; i++) {
                visited[i] = false;
            }
            for (int i = 0; i < N; i++) {
                if (visited[i] == false) {
                    topological_sort_Rec(i, visited, st);

                }
            }
            transpose_graph();
            for (int i = 0; i < N; i++) {
                visited[i] = false;
            }
            while (st.isEmpty() == false) {
                int x = st.pop();
                if (visited[x] == false) {
                    DFSRec_transpose(x, visited);
                    System.out.println();
                }
            }

        }

        public static void transpose_graph() {
            System.out.println(".........entering into transpose function..........");

            for (int i = 0; i < N; i++) {
                System.out.println(".........for i = " + i);
                LinkedList<Edge> ll = edge[i];
                System.out.println(".........size for i = " + i + " is --->" + ll.size());
                for (int j = 0; j < ll.size(); j++) {
                    System.out.println(".........for j = " + j);
                    System.out.println(".........reversing s and d..........");
                    int s = ll.get(j).src;
                    int d = ll.get(j).dest;
                    edge_t[d].add(new Edge(d, s));

                }
            }

        }

        //////// bridge in a graph\\\\\\\\\\\\\\\\\\\\\
        public static void bridge_in_graph() {
            int dt[] = new int[N];
            int low[] = new int[N];
            int parent[] = new int[N];
            Boolean visited[] = new Boolean[N];
            for (int i = 0; i < N; i++) {
                visited[i] = false;
            }

            int time = 0;

            for (int i = 0; i < N; i++) {
                if (visited[i] == false) {
                    dfs_bridge(i, visited, dt, low, -1, time);
                }

            }
        }

        public static void dfs_bridge(int src, Boolean visited[], int dt[], int low[], int parent, int time) {
            visited[src] = true;
            dt[src] = low[src] = time++;

            LinkedList<Edge> ll = edge[src];

            for (int i = 0; i < ll.size(); i++) {
                Edge et = ll.get(i);
                int dst = et.dest;
                if (dst == parent) {
                    continue;
                } else if (visited[dst] == false) {
                    dfs_bridge(dst, visited, dt, low, src, time);
                    low[src] = Math.min(low[src], low[dst]);
                    if (dt[src] < low[dst]) {
                        System.out.println("there is a bridge from ----" + src + " to destination----" + dst);
                    }
                } else {
                    low[src] = Math.min(low[src], dt[dst]);
                }
            }

        }

        ////////////// articulation point using
        /// tarjon algorithm\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\
        public static void articulation_point() {
            int dt[] = new int[N];
            int low[] = new int[N];
            Boolean visited[] = new Boolean[N];
            Boolean at[] = new Boolean[N];
            for (int i = 0; i < N; i++) {
                visited[i] = false;
                at[i] = false;
            }
            int time = 0;
            for (int i = 0; i < N; i++) {
                if (visited[i] == false) {
                    dfs_articulation(i, dt, low, visited, -1, time, at);
                }
            }
            for (int i = 0; i < N; i++) {
                if (at[i] == true) {
                    System.out.println(i + " is a articulation point");
                }
            }
        }

        public static void dfs_articulation(int src, int dt[], int low[], Boolean visited[], int parent, int time,
                Boolean at[]) {
            visited[src] = true;
            dt[src] = low[src] = ++time;
            int children = 0;

            LinkedList<Edge> ll = edge[src];
            for (int i = 0; i < N; i++) {
                Edge et = ll.get(i);
                int dst = et.dest;
                if (dst == parent) {
                    continue;
                } else if (visited[dst] == true && dst != parent) {
                    low[src] = Math.min(low[src], dt[dst]);
                } else {
                    dfs_articulation(dst, dt, low, visited, src, time, at);
                    low[src] = Math.min(low[src], low[dst]);
                    if (dt[src] <= low[dst] && parent != -1) {
                        // curr is articulation point
                        at[src] = true;
                    }
                    children++;

                }
            }
            if (children > 0 && parent == -1) {
                at[src] = true;

            }
        }
    }

    public static void main(String args[]) {
        /////////////////////////////////////////////////
        Graph graph = new Graph(7);
        graph.add_edge_directed(1, 0);
        graph.add_edge_directed(0, 2);
        graph.add_edge_directed(3, 0);
        graph.add_edge_directed(2, 3);

        // graph.print();
        // graph.BFS();
        // graph.DFS();
        graph.printAllPath(0, 5);

        if (graph.cycleInUndirected()) {
            System.out.println("cycle is found in graph");
        } else {
            System.out.println("cycle is not found in graph");
        }

        //////////////////////////////////////////////////
        System.out.println(".........topological sort for the graph..........");
        Graph graph1 = new Graph(6);
        graph1.add_edge_directed(5, 2);
        graph1.add_edge_directed(5, 0);
        graph1.add_edge_directed(4, 0);
        graph1.add_edge_directed(4, 1);
        graph1.add_edge_directed(3, 1);
        graph1.add_edge_directed(2, 3);
        graph1.topological_sort();

        //////////////////////////////////////////////////
        System.out.println(".........cycle in undirected graph..........");
        Graph graph2 = new Graph(7);
        graph2.add_edge_undirected(0, 1);
        graph2.add_edge_undirected(0, 2);
        graph2.add_edge_undirected(1, 3);
        graph2.add_edge_undirected(2, 4);
        graph2.add_edge_undirected(3, 4);
        graph2.add_edge_undirected(3, 5);
        graph2.add_edge_undirected(4, 5);
        graph2.add_edge_undirected(5, 6);
        if (graph2.IsCycleUg()) {
            System.out.println(".........cycle in undirected graph is found..........");
        } else {
            System.out.println(".........cycle in undirected graph is not present..........");
        }
        System.out.println(".........Dijkstra shortest path algorithm..........");
        Graph graph3 = new Graph(6);
        graph3.add_edge_directed(0, 1, 2);
        graph3.add_edge_directed(0, 2, 4);
        graph3.add_edge_directed(1, 2, 1);
        graph3.add_edge_directed(1, 3, 7);
        graph3.add_edge_directed(2, 4, 3);
        graph3.add_edge_directed(4, 3, 2);
        graph3.add_edge_directed(3, 5, 1);
        graph3.add_edge_directed(4, 5, 5);
        graph3.dijkstra(0);

        System.out.println(".........bellman shortest path algorithm..........");
        Graph graph4 = new Graph(5);
        graph4.add_edge_directed(1, 3, 2);
        graph4.add_edge_directed(4, 3, -1);
        graph4.add_edge_directed(2, 4, 1);
        graph4.add_edge_directed(1, 2, 1);
        graph4.add_edge_directed(0, 1, 5);
        graph4.BellmanFord(0);

        System.out.println(".........prim minimum spanning tree..........");
        Graph graph5 = new Graph(9);
        graph5.add_edge_undirected(0, 1, 4);
        graph5.add_edge_undirected(0, 7, 8);
        graph5.add_edge_undirected(1, 7, 11);
        graph5.add_edge_undirected(1, 2, 8);
        graph5.add_edge_undirected(7, 8, 7);
        graph5.add_edge_undirected(7, 6, 1);
        graph5.add_edge_undirected(2, 8, 2);
        graph5.add_edge_undirected(8, 6, 6);
        graph5.add_edge_undirected(2, 3, 7);
        graph5.add_edge_undirected(2, 5, 4);
        graph5.add_edge_undirected(6, 5, 2);
        graph5.add_edge_undirected(3, 5, 14);
        graph5.add_edge_undirected(3, 4, 9);
        graph5.add_edge_undirected(5, 4, 10);
        graph5.prim_MST();

        ///////////////////////////////////////////////////////////////////////
        System.out.println(".........kosaraju algorithm..........");
        Graph graph6 = new Graph(5);
        graph6.add_edge_directed(1, 0);
        graph6.add_edge_directed(0, 2);
        graph6.add_edge_directed(2, 1);
        graph6.add_edge_directed(0, 3);
        graph6.add_edge_directed(3, 4);
        graph6.kosarajuAlgo();

        System.out.println(".........bridge in a graph using trojan algorithm..........");
        Graph graph7 = new Graph(6);
        graph7.add_edge_undirected(0, 1);
        graph7.add_edge_undirected(0, 2);
        graph7.add_edge_undirected(1, 2);
        graph7.add_edge_undirected(0, 3);
        graph7.add_edge_undirected(3, 4);
        graph7.bridge_in_graph();

        System.out.println(".........articulation point in a graph using trojan algorithm..........");
        Graph graph8 = new Graph(5);
        graph8.add_edge_undirected(0, 1);
        graph8.add_edge_undirected(1, 4);
        graph8.add_edge_undirected(4, 3);
        graph8.add_edge_undirected(4, 2);
        graph8.add_edge_undirected(2, 3);
        graph8.articulation_point();

    }

}
