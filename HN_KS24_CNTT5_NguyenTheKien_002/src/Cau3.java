//Câu 3: Tư duy Thuật toán nâng cao

public class Cau3 {
    public static boolean isExist(int[] arr, int size, int value) {
        for (int i = 0; i < size; i++) {
            if (arr[i] == value) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {

        // Ví dụ
        int[] A = {1, 2, 2, 3, 5};
        int[] B = {2, 2, 5, 6};

        int[] result = new int[A.length];
        int k = 0;
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < B.length; j++) {
                if (A[i] == B[j]) {
                    if (!isExist(result, k, A[i])) {
                        result[k] = A[i];
                        k++;
                    }
                }
            }
        }

        System.out.println("");

        for (int i = 0; i < k; i++) {
            System.out.print(result[i] + " ");
        }
    }
}