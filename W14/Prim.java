import java.util.*;

class Cost implements Comparable<Cost> {
    public int r, v;   // r: trọng số cạnh, v: đỉnh kề

    public Cost(int cost, int vertex) {
        r = cost;
        v = vertex;
    }

    @Override
    public int compareTo(Cost c) {
        if (r < c.r) return -1;
        if (r > c.r) return 1;
        if (v < c.v) return -1;
        if (v > c.v) return 1;
        return 0;
    }
}

public class Prim {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();   // số đỉnh
        int m = sc.nextInt();   // số cạnh

        // Xây dựng đồ thị bằng danh sách kề
        List<List<Cost>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < m; i++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            int w = sc.nextInt();
            adj.get(u).add(new Cost(w, v));   // vô hướng: thêm cả 2 chiều
            adj.get(v).add(new Cost(w, u));
        }

        // Thuật toán Prim
        boolean[] visited = new boolean[n];
        PriorityQueue<Cost> pq = new PriorityQueue<>();
        long total = 0;

        // Bắt đầu từ đỉnh 0
        pq.add(new Cost(0, 0));

        while (!pq.isEmpty()) {
            Cost cur = pq.poll();          // cạnh nhỏ nhất
            int u = cur.v;

            if (visited[u]) continue;      // đã thăm thì bỏ qua

            visited[u] = true;
            total += cur.r;                // lấy cạnh này vào MST

            for (Cost next : adj.get(u)) {
                if (!visited[next.v]) {
                    pq.add(next);
                }
            }
        }

        System.out.println(total);
    }
}
