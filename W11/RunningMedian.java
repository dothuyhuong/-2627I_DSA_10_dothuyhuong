import java.util.Locale;
import java.util.Scanner;
import java.util.TreeSet;

public class RunningMedian {

    // Mỗi phần tử gồm giá trị và thứ tự nhập, để TreeSet giữ được các số bằng nhau
    static class Node implements Comparable<Node> {
        int value;
        int index;

        Node(int value, int index) {
            this.value = value;
            this.index = index;
        }

        @Override
        public int compareTo(Node other) {
            // So sánh giá trị trước, nếu bằng nhau thì so sánh thứ tự
            if (value != other.value) {
                return Integer.compare(value, other.value);
            }
            return Integer.compare(index, other.index);
        }
    }

    public static double[] runningMedian(int[] a) {
        TreeSet<Node> tree = new TreeSet<>();
        double[] result = new double[a.length];
        Node mid = null;

        for (int i = 0; i < a.length; i++) {
            Node node = new Node(a[i], i);
            tree.add(node);
            int size = tree.size();

            // Bước 1: Cập nhật phần tử giữa
            if (size == 1) {
                mid = node;
            } else if (size % 2 == 0 && node.compareTo(mid) < 0) {
                mid = tree.lower(mid);
            } else if (size % 2 == 1 && node.compareTo(mid) > 0) {
                mid = tree.higher(mid);
            }

            // Bước 2: Tính trung vị
            if (size % 2 == 1) {
                result[i] = mid.value;
            } else {
                result[i] = (mid.value + tree.higher(mid).value) / 2.0;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        // In 1 chữ số thập phân, Locale.US để dùng dấu chấm
        for (double median : runningMedian(a)) {
            System.out.printf(Locale.US, "%.1f%n", median);
        }
    }
}