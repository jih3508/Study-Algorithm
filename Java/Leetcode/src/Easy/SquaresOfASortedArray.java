package Easy;

import java.util.Arrays;

public class SquaresOfASortedArray {

    public int[] sortedSquares(int[] nums) {

        int size = nums.length;
        int[] result = new int[size];
        int left = 0;
        int right = size - 1;

        // 가장 큰 제곱값은 항상 양끝 중 하나 — 그래서 뒤에서부터 채운다
        for (int i = size - 1; i >= 0; i--) {
            // 음수가 있으므로 원래 값이 아니라 제곱값으로 비교한다
            int leftSquare = nums[left] * nums[left];
            int rightSquare = nums[right] * nums[right];

            // 같으면 어느 쪽을 먼저 넣어도 결과가 같다
            if (leftSquare > rightSquare) {
                result[i] = leftSquare;
                left++;
            } else {
                result[i] = rightSquare;
                right--;
            }
        }

        return result;
    }

    public static void main(String[] args) {

        SquaresOfASortedArray solution = new SquaresOfASortedArray();
        System.out.println(Arrays.toString(solution.sortedSquares(new int[]{-4, -1, 0, 3, 10})));
        System.out.println(Arrays.toString(solution.sortedSquares(new int[]{-7, -3, 2, 3, 11})));
    }

}
