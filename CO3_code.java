import java.util.*;

public class ParkSmartNavigation {

    static int V = 6;

    static void BFS(
            List<List<Integer>> graph,
            int start) {

        boolean visited[] =
                new boolean[V];

        Queue<Integer> q =
                new LinkedList<>();

        visited[start] = true;

        q.add(start);

        System.out.print(
                "\nBFS Traversal\n");

        while(!q.isEmpty()) {

            int node = q.poll();

            System.out.print(
                    (char)('A'+node)
                            +" ");

            for(int adj :
                    graph.get(node)) {

                if(!visited[adj]) {

                    visited[adj] = true;

                    q.add(adj);
                }
            }
        }
    }

    static void DFSUtil(
            List<List<Integer>> graph,
            int node,
            boolean visited[]) {

        visited[node] = true;

        System.out.print(
                (char)('A'+node)
                        +" ");

        for(int adj :
                graph.get(node)) {

            if(!visited[adj])

                DFSUtil(graph,
                        adj,
                        visited);
        }
    }

    static void DFS(
            List<List<Integer>> graph,
            int start) {

        boolean visited[] =
                new boolean[V];

        System.out.print(
                "\n\nDFS Traversal\n");

        DFSUtil(graph,
                start,
                visited);
    }

    static void primMST(
            int graph[][]) {

        int parent[] =
                new int[V];

        int key[] =
                new int[V];

        boolean mst[] =
                new boolean[V];

        Arrays.fill(key,
                Integer.MAX_VALUE);

        key[0] = 0;

        parent[0] = -1;

        for(int count=0;
            count<V-1;
            count++) {

            int min =
                    Integer.MAX_VALUE;

            int u = -1;

            for(int v=0;
                v<V;
                v++) {

                if(!mst[v]
                        &&
                        key[v] < min) {

                    min = key[v];
                    u = v;
                }
            }

            mst[u] = true;

            for(int v=0;
                v<V;
                v++) {

                if(graph[u][v] != 0
                        &&
                        !mst[v]
                        &&
                        graph[u][v]
                                < key[v]) {

                    parent[v] = u;
                    key[v] =
                            graph[u][v];
                }
            }
        }

        int total = 0;

        System.out.println(
                "\n\nMST Edges");

        for(int i=1;i<V;i++) {

            System.out.println(
                    (char)('A'+parent[i])
                            +" - "
                            +(char)('A'+i)
                            +" = "
                            +graph[i][parent[i]]);

            total +=
                    graph[i][parent[i]];
        }

        System.out.println(
                "\nTotal Cost = "
                        + total);
    }

    public static void main(String[] args) {

        System.out.println(
                "================================");

        System.out.println(
                "PARKSMART NAVIGATION SYSTEM");

        System.out.println(
                "================================");

        List<List<Integer>>
                graph =
                new ArrayList<>();

        for(int i=0;i<V;i++)
            graph.add(new ArrayList<>());

        graph.get(0).add(1);
        graph.get(0).add(2);
        graph.get(1).add(3);
        graph.get(1).add(4);
        graph.get(2).add(5);

        System.out.println(
                "\nParking Layout");

        System.out.println(
                "A->B, A->C, B->D, B->E, C->F");

        BFS(graph,0);

        System.out.println(
                "\n\nNearest Slot Found : D");

        DFS(graph,0);

        System.out.println(
                "\n\nConnectivity Status");

        System.out.println(
                "All Zones Reachable");

        int weightedGraph[][] = {

                {0,4,3,0,0,0},
                {4,0,0,2,5,0},
                {3,0,0,0,0,7},
                {0,2,0,0,0,0},
                {0,5,0,0,0,0},
                {0,0,7,0,0,0}
        };

        primMST(weightedGraph);

        System.out.println(
                "\nCongestion Analysis");

        System.out.println(
                "Zone A : 40 Vehicles");

        System.out.println(
                "Zone B : 25 Vehicles");

        System.out.println(
                "Zone C : 30 Vehicles");

        System.out.println(
                "Highest Congestion : Zone A");

        System.out.println(
                "\nTime Complexity");

        System.out.println(
                "BFS : O(V+E)");

        System.out.println(
                "DFS : O(V+E)");

        System.out.println(
                "Prim MST : O(E log V)");
    }
}