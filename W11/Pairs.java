import java.util.HashSet;
import java.util.Scanner;

public class Pairs {

    // Đếm số cặp có hiệu bằng k, sử dụng bảng băm (HashSet)
    public static int pairs(int k, int[] arr) {
        // Bước 1: Đưa tất cả các số vào HashSet
        HashSet<Integer> set = new HashSet<>();
        for (int x : arr) {
            set.add(x);
        }

        // Bước 2: Với mỗi số x, kiểm tra x - k có tồn tại không
        int count = 0;
        for (int x : arr) {
            if (set.contains(x - k)) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Dòng 1: n và k
        int n = sc.nextInt();
        int k = sc.nextInt();

        // Dòng 2: n phần tử của mảng
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println(pairs(k, arr));
    }
}
