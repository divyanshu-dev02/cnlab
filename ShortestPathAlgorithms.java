import java.util.*;

public class ShortestPathAlgorithms {
    static final int INF = Integer.MAX_VALUE;

    static void bellmanFord(int[][] g, int n, int s) {
        long[] d = new long[n];
        Arrays.fill(d, INF);
        d[s] = 0;

        for (int i = 0; i < n; i++) {
            for (int u = 0; u < n; u++) {
                for (int v = 0; v < n; v++) {
                    if (g[u][v] != 0 && d[u] != INF &&
                            d[u] + g[u][v] < d[v]) {

                        if (i == n - 1) {
                            System.out.println("Graph contains negative weight cycle");
                            return;
                        }

                        d[v] = d[u] + g[u][v];
                    }
                }
            }
        }

        System.out.println("\nBellman-Ford Algorithm (Shortest Paths from Source " + s + "):");

        for (int i = 0; i < n; i++)
            System.out.println("Node " + i + ": " +
                    (d[i] == INF ? "INF" : d[i]));
    }

    static void pathVectorRouting(int[][] g, int n) {
        long[][] r = new long[n][n];

        for (int i = 0; i < n; i++)
            for (int j = 0; j < n; j++)
                r[i][j] = i == j ? 0 :
                        g[i][j] != 0 ? g[i][j] : INF;

        for (int k = 0; k < n; k++)
            for (int i = 0; i < n; i++)
                for (int j = 0; j < n; j++)
                    if (r[i][k] != INF && r[k][j] != INF)
                        r[i][j] = Math.min(r[i][j],
                                r[i][k] + r[k][j]);

        for (int i = 0; i < n; i++) {
            if (r[i][i] < 0 || g[i][i] < 0) {
                System.out.println("Graph contains negative weight cycle");
                return;
            }
        }

        System.out.println("\nPath Vector Routing (Final Routing Tables):");

        for (int i = 0; i < n; i++) {
            System.out.print("Routing Table for Node " + i + ": ");

            for (int j = 0; j < n; j++)
                System.out.print((r[i][j] == INF ? "INF" : r[i][j]) + " ");

            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of nodes: ");
        int n = sc.nextInt();
        int[][] g = new int[n][n];

        System.out.print("Enter the number of edges: ");
        int e = sc.nextInt();

        System.out.println("Enter the edges in the format (u, v, weight):");

        for (int i = 0; i < e; i++)
            g[sc.nextInt()][sc.nextInt()] = sc.nextInt();

        System.out.print("\nEnter the source node for Bellman-Ford: ");
        int s = sc.nextInt();

        bellmanFord(g, n, s);
        pathVectorRouting(g, n);

        sc.close();
    }
}