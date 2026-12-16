import java.util.*;

// Cạnh của đồ thị
class Edge implements Comparable<Edge> {
    int u, v, w;

    Edge(int u, int v, int w) {
        this.u = u;
        this.v = v;
        this.w = w;
    }

    @Override
    public int compareTo(Edge e) {
        return Integer.compare(w, e.w);   // sắp xếp theo trọng số tăng dần
    }
}

// Cấu trúc Union-Find
class UnionFind {
    int[] parent;
    int[] rank;

    UnionFind(int n) {
        parent = new int[n];
        rank = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;   // ban đầu mỗi đỉnh là một tập riêng
        }
    }

    // Tìm đại diện của tập chứa x (có nén đường đi)
    int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    // Gộp hai tập, trả về true nếu gộp được (tức là khác tập)
    boolean union(int a, int b) {
        int ra = find(a);
        int rb = find(b);
        if (ra == rb) return false;   // cùng tập -> sẽ tạo chu trình

        if (rank[ra] < rank[rb]) {
            parent[ra] = rb;
        } else if (rank[ra] > rank[rb]) {
            parent[rb] = ra;
        } else {
            parent[rb] = ra;
            rank[ra]++;
        }
        return true;
    }
}

public class Kruskal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();   // số đỉnh
        int m = sc.nextInt();   // số cạnh

        List<Edge> edges = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            int w = sc.nextInt();
            edges.add(new Edge(u, v, w));
        }

        Collections.sort(edges);   // sắp xếp cạnh theo trọng số

        UnionFind uf = new UnionFind(n);
        long total = 0;
        int count = 0;   // số cạnh đã chọn

        for (Edge e : edges) {
            if (uf.union(e.u, e.v)) {   // hai đầu khác tập -> chọn cạnh
                total += e.w;
                count++;
                if (count == n - 1) break;   // đủ n-1 cạnh thì dừng
            }
        }

        System.out.println(total);
    }
}