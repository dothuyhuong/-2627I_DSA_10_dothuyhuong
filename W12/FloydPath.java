import java.util.*;

public class FloydPath {
    static final int INF = 1_000_000_000;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Nhập số đỉnh n và số cạnh m
        int n = sc.nextInt();
        int m = sc.nextInt();

        int[][] d = new int[n + 1][n + 1];
        int[][] next = new int[n + 1][n + 1];

        // 2. Khởi tạo
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                d[i][j] = (i == j) ? 0 : INF;
                next[i][j] = -1;             // -1: chưa có đường
            }
        }

        // 3. Nhập m cạnh: u v w (cạnh có hướng từ u đến v, trọng số w)
        for (int e = 0; e < m; e++) {
            int u = sc.nextInt();
            int v = sc.nextInt();
            int w = sc.nextInt();
            d[u][v] = w;
            next[u][v] = v;

            // Nếu đồ thị VÔ HƯỚNG thì bỏ comment 2 dòng dưới:
            // d[v][u] = w;
            // next[v][u] = u;
        }

        // 4. Floyd + lưu vết
        for (int k = 1; k <= n; k++) {
            for (int i = 1; i <= n; i++) {
                for (int j = 1; j <= n; j++) {
                    if (d[i][k] < INF && d[k][j] < INF
                            && d[i][k] + d[k][j] < d[i][j]) {
                        d[i][j] = d[i][k] + d[k][j];
                        next[i][j] = next[i][k];
                    }
                }
            }
        }

        // 5. Nhập các truy vấn: hỏi đường đi từ s đến t
        int q = sc.nextInt();
        while (q-- > 0) {
            int s = sc.nextInt();
            int t = sc.nextInt();

            if (d[s][t] >= INF) {
                System.out.println("Khong co duong di tu " + s + " den " + t);
            } else {
                System.out.println("Do dai = " + d[s][t]
                        + ", duong di: " + getPath(next, s, t));
            }
        }
    }

    // Lần theo next để dựng đường đi từ u đến v
    static List<Integer> getPath(int[][] next, int u, int v) {
        List<Integer> path = new ArrayList<>();
        if (u == v) {
            path.add(u);
            return path;
        }
        if (next[u][v] == -1) return path;
        path.add(u);
        while (u != v) {
            u = next[u][v];
            path.add(u);
        }
        return path;
    }
}
