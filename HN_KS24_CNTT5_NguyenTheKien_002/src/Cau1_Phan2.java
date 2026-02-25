// 1. Phần 2:

public class Cau1_Phan2 {
    public static void main(String[] args) {

        String input = "leetcode";
        input = input.toLowerCase();
        int minCount = 1;
        char result = ' ';
        for (int i = 0; i < input.length(); i++) {

            char c = input.charAt(i);

            if (c == ' ') continue;

            int count = 0;

            for (int j = 0; j < input.length(); j++) {
                if (input.charAt(j) == c) {
                    count++;
                }
            }

            if (count <= minCount) {
                minCount = count;
                result = c;
            }
        }
        System.out.println(result + " (xuất hiện " + minCount + " lần)");
    }
}