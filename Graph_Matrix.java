// public class Graph_Matrix {
//     private int V;              // number of vertices
//     private boolean[][] adj;    // adjacency matrix

//     public Graph_Matrix(int V) {
//         this.V = V;
//         adj = new boolean[V][V];
//     }

//     public void addEdgeDirected(int u, int v) {
//         if (isValidVertex(u) && isValidVertex(v)) {
//             adj[u][v] = true;
//         }
//     }

//     public void addEdgeUndirected(int u, int v) {
//         if (isValidVertex(u) && isValidVertex(v)) {
//             adj[u][v] = true;
//             adj[v][u] = true;
//         }
//     }

//     private boolean isValidVertex(int v) {
//         return v >= 0 && v < V;
//     }

//     /**
//      * Enhanced Print Function
//      * Prints the matrix with formatted headers and spacing
//      */
//     public void printMatrix() {
//         System.out.println("\n--- Adjacency Matrix Representation ---");
        
//         // Print column headers
//         System.out.print("    "); // Initial spacing for row labels
//         for (int i = 0; i < V; i++) {
//             System.out.print(i + " ");
//         }
//         System.out.println("\n   " + "-".repeat(V * 2));

//         // Print rows
//         for (int i = 0; i < V; i++) {
//             System.out.print(i + " | "); // Row header
//             for (int j = 0; j < V; j++) {
//                 System.out.print((adj[i][j] ? "1 " : "0 "));
//             }
//             System.out.println();
//         }
//         System.out.println();
//     }

//     public static void main(String[] args) {
//         Graph_Matrix g = new Graph_Matrix(4);
//         g.addEdgeUndirected(0, 1);
//         g.addEdgeUndirected(0, 2);
//         g.addEdgeUndirected(1, 3);
        
//         g.printMatrix();
//     }
// }


//BFS using adjacency matrix


// import java.util.LinkedList;
// import java.util.Queue;

// public class Graph_Matrix {
//     private int V;              // number of vertices
//     private boolean[][] adj;    // adjacency matrix

//     // Constructor
//     public Graph_Matrix(int V) {
//         this.V = V;
//         adj = new boolean[V][V];
//     }

//     // Add edge u - v (undirected)
//     public void addEdgeUndirected(int u, int v) {
//         if (isValidVertex(u) && isValidVertex(v)) {
//             adj[u][v] = true;
//             adj[v][u] = true;
//         }
//     }

//     public boolean hasEdge(int u, int v) {
//         return adj[u][v];
//     }

//     private boolean isValidVertex(int v) {
//         return v >= 0 && v < V;
//     }

//     // Breadth First Search Logic
//     public void bfs(int src) {
//         if (!isValidVertex(src)) return;

//         boolean[] visited = new boolean[V];
//         Queue<Integer> q = new LinkedList<>();

//         visited[src] = true;
//         q.offer(src);

//         System.out.print("BFS starting from node " + src + ": ");

//         while (!q.isEmpty()) {
//             int node = q.poll();
//             System.out.print(node + " ");

//             // Explore all neighbors via adjacency matrix row
//             for (int v = 0; v < V; v++) {
//                 // If there is an edge and the neighbor hasn't been visited
//                 if (adj[node][v] && !visited[v]) {
//                     visited[v] = true;
//                     q.offer(v);
//                 }
//             }
//         }
//         System.out.println();
//     }

//     // Enhanced Print Function for the Matrix
//     public void printMatrix() {
//         System.out.println("\n--- Adjacency Matrix ---");
//         System.out.print("    "); 
//         for (int i = 0; i < V; i++) System.out.print(i + " ");
//         System.out.println("\n   " + "-".repeat(V * 2));

//         for (int i = 0; i < V; i++) {
//             System.out.print(i + " | ");
//             for (int j = 0; j < V; j++) {
//                 System.out.print((adj[i][j] ? "1 " : "0 "));
//             }
//             System.out.println();
//         }
//         System.out.println();
//     }

//     public static void main(String[] args) {
//         // Initialize graph with 5 vertices
//         Graph_Matrix g = new Graph_Matrix(5);
        
//         // Add edges
//         g.addEdgeUndirected(0, 1);
//         g.addEdgeUndirected(0, 2);
//         g.addEdgeUndirected(1, 3);
//         g.addEdgeUndirected(2, 4);

//         // Display the structure
//         g.printMatrix();

//         // Perform BFS
//         g.bfs(0); // Expected: 0 1 2 3 4 
//     }
// }


// DFS Using Adjacency Matrix


// public class Graph_Matrix {
//     private int V;              // number of vertices
//     private boolean[][] adj;    // adjacency matrix

//     // Constructor
//     public Graph_Matrix(int V) {
//         this.V = V;
//         adj = new boolean[V][V];
//     }

//     // Add edge u - v (undirected)
//     public void addEdgeUndirected(int u, int v) {
//         if (isValidVertex(u) && isValidVertex(v)) {
//             adj[u][v] = true;
//             adj[v][u] = true;
//         }
//     }

//     private boolean isValidVertex(int v) {
//         return v >= 0 && v < V;
//     }

//     // DFS Wrapper Function
//     public void dfs(int src) {
//         if (!isValidVertex(src)) return;

//         boolean[] visited = new boolean[V];
//         System.out.print("DFS starting from node " + src + ": ");
//         dfsUtil(src, visited);
//         System.out.println();
//     }

//     // Recursive Utility Function for DFS
//     private void dfsUtil(int node, boolean[] visited) {
//         // Mark current node as visited and print it
//         visited[node] = true;
//         System.out.print(node + " ");

//         // Check the row in the adjacency matrix for neighbors
//         for (int v = 0; v < V; v++) {
//             // If there is an edge and the neighbor is not visited
//             if (adj[node][v] && !visited[v]) {
//                 dfsUtil(v, visited);
//             }
//         }
//     }

//     // Enhanced Print Function for the Matrix
//     public void printMatrix() {
//         System.out.println("\n--- Adjacency Matrix ---");
//         System.out.print("    "); 
//         for (int i = 0; i < V; i++) System.out.print(i + " ");
//         System.out.println("\n   " + "-".repeat(V * 2));

//         for (int i = 0; i < V; i++) {
//             System.out.print(i + " | ");
//             for (int j = 0; j < V; j++) {
//                 System.out.print((adj[i][j] ? "1 " : "0 "));
//             }
//             System.out.println();
//         }
//         System.out.println();
//     }

//     public static void main(String[] args) {
//         // Create graph with 5 vertices
//         Graph_Matrix g = new Graph_Matrix(5);

//         // Add edges (using your reference structure)
//         g.addEdgeUndirected(0, 1);
//         g.addEdgeUndirected(0, 2);
//         g.addEdgeUndirected(1, 3);
//         g.addEdgeUndirected(2, 4);

//         // Show the matrix
//         g.printMatrix();

//         // Perform Recursive DFS
//         g.dfs(0); // Expected: 0 1 3 2 4
//     }
// }




// Iterative DFS using a stack


// import java.util.Stack;

// public class Graph_Matrix {
//     private int V;              // number of vertices
//     private boolean[][] adj;    // adjacency matrix

//     // Constructor
//     public Graph_Matrix(int V) {
//         this.V = V;
//         adj = new boolean[V][V];
//     }

//     // Add edge u - v (undirected)
//     public void addEdgeUndirected(int u, int v) {
//         if (isValidVertex(u) && isValidVertex(v)) {
//             adj[u][v] = true;
//             adj[v][u] = true;
//         }
//     }

//     private boolean isValidVertex(int v) {
//         return v >= 0 && v < V;
//     }

//     // Iterative Depth First Search using a Stack
//     public void dfsIterative(int src) {
//         if (!isValidVertex(src)) return;

//         boolean[] visited = new boolean[V];
//         Stack<Integer> stack = new Stack<>();

//         stack.push(src);

//         System.out.print("Iterative DFS starting from node " + src + ": ");

//         while (!stack.isEmpty()) {
//             int node = stack.pop();

//             // In iterative DFS, mark visited after popping
//             if (!visited[node]) {
//                 visited[node] = true;
//                 System.out.print(node + " ");

//                 /* 
//                  * Push neighbors in reverse order (V-1 down to 0).
//                  * This ensures that the lowest-indexed neighbor is on 
//                  * top of the stack and processed first, matching 
//                  * the behavior of recursive DFS.
//                  */
//                 for (int v = V - 1; v >= 0; v--) {
//                     if (adj[node][v] && !visited[v]) {
//                         stack.push(v);
//                     }
//                 }
//             }
//         }
//         System.out.println();
//     }

//     // Enhanced Print Function for the Matrix
//     public void printMatrix() {
//         System.out.println("\n--- Adjacency Matrix ---");
//         System.out.print("    "); 
//         for (int i = 0; i < V; i++) System.out.print(i + " ");
//         System.out.println("\n   " + "-".repeat(V * 2));

//         for (int i = 0; i < V; i++) {
//             System.out.print(i + " | ");
//             for (int j = 0; j < V; j++) {
//                 System.out.print((adj[i][j] ? "1 " : "0 "));
//             }
//             System.out.println();
//         }
//         System.out.println();
//     }

//     public static void main(String[] args) {
//         // Create graph with 5 vertices
//         Graph_Matrix g = new Graph_Matrix(5);

//         // Add edges
//         g.addEdgeUndirected(0, 1);
//         g.addEdgeUndirected(0, 2);
//         g.addEdgeUndirected(1, 3);
//         g.addEdgeUndirected(2, 4);

//         // Show the matrix structure
//         g.printMatrix();

//         // Perform Iterative DFS
//         g.dfsIterative(0); // Expected: 0 1 3 2 4
//     }
// }


// Directed cycle detection



public class Graph_Matrix {
    private int V;              // number of vertices
    private boolean[][] adj;    // adjacency matrix

    // Constructor
    public Graph_Matrix(int V) {
        this.V = V;
        adj = new boolean[V][V];
    }

    // Add directed edge u -> v
    public void addEdgeDirected(int u, int v) {
        if (isValidVertex(u) && isValidVertex(v)) {
            adj[u][v] = true;
        }
    }

    private boolean isValidVertex(int v) {
        return v >= 0 && v < V;
    }

    /**
     * Main function to check for cycles in the directed graph
     */
    public boolean hasDirectedCycle() {
        boolean[] visited = new boolean[V];
        boolean[] recStack = new boolean[V]; // Keeps track of nodes in the current recursion path

        for (int i = 0; i < V; i++) {
            if (!visited[i]) {
                if (dfsDirected(i, visited, recStack)) {
                    return true;
                }
            }
        }
        return false;
    }

    // Recursive helper function
    private boolean dfsDirected(int node, boolean[] visited, boolean[] recStack) {
        visited[node] = true;
        recStack[node] = true; // Add to current recursion path

        // Explore neighbors via adjacency matrix
        for (int v = 0; v < V; v++) {
            if (adj[node][v]) {
                // If the neighbor is not visited, recurse
                if (!visited[v]) {
                    if (dfsDirected(v, visited, recStack)) return true;
                } 
                // If the neighbor is already in the recursion stack, we found a back-edge (cycle)
                else if (recStack[v]) {
                    return true;
                }
            }
        }

        // Backtrack: Remove node from recursion stack before returning
        recStack[node] = false;
        return false;
    }

    // Enhanced Print Function
    public void printMatrix() {
        System.out.println("\n--- Directed Adjacency Matrix ---");
        System.out.print("    "); 
        for (int i = 0; i < V; i++) System.out.print(i + " ");
        System.out.println("\n   " + "-".repeat(V * 2));

        for (int i = 0; i < V; i++) {
            System.out.print(i + " | ");
            for (int j = 0; j < V; j++) {
                System.out.print((adj[i][j] ? "1 " : "0 "));
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Graph_Matrix g = new Graph_Matrix(4);

        // Creating a cycle: 0 -> 1 -> 2 -> 0
        g.addEdgeDirected(0, 1);
        g.addEdgeDirected(1, 2);
        g.addEdgeDirected(2, 0); 
        g.addEdgeDirected(2, 3);

        g.printMatrix();

        if (g.hasDirectedCycle()) {
            System.out.println("\nResult: Graph contains a directed cycle.");
        } else {
            System.out.println("\nResult: Graph is a DAG (Directed Acyclic Graph).");
        }
    }
}
