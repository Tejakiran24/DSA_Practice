import java.util.*;

class Graph {
    ArrayList<ArrayList<Integer>> adjList;
    int vertices;

    Graph(int v) {
        vertices = v;
        adjList = new ArrayList<>();

        for (int i = 0; i < v; i++) {
            adjList.add(new ArrayList<>());
        }
    }

    void addEdge(int u, int v) {
        adjList.get(u).add(v);
        adjList.get(v).add(u); 
    }

    void displayGraph() {
        for (int i = 0; i < vertices; i++) {
            System.out.print(i + " -> ");
            for (int node : adjList.get(i)) {
                System.out.print(node + " ");
            }
            System.out.println();
        }
    }
}

public class GraphList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of vertices: ");
        int v = sc.nextInt();

        int e = v - 1; 
        System.out.println("Enter " + e + " edges:");

        Graph g = new Graph(v);

        for (int i = 0; i < e; i++) {
            int u = sc.nextInt();
            int v1 = sc.nextInt();
            g.addEdge(u, v1);
        }

        System.out.println("\nAdjacency List (No Cycle Graph):");
        g.displayGraph();
    }
}
