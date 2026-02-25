// 2. Phan1:

public class Cau2_Phan1 {
    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};
        int n = 5;
        int x = 30;

        int k = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] != x) {
                arr[k] = arr[i];
                k++;
            }
        }

        System.out.println("Mảng sau khi xóa:");

        for (int i = 0; i < k; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}