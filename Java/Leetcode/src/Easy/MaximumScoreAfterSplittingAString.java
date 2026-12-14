package Easy;

import java.util.Arrays;

public class MaximumScoreAfterSplittingAString {

    public int maxScore(String s) {

        int size = s.length();

        // 아직 아무것도 왼쪽으로 넘기지 않았으니 1은 전부 오른쪽에 있다
        int rightOnes = 0;
        for (int i = 0; i < size; i++) {
            rightOnes += s.charAt(i) == '1' ? 1 : 0;
        }

        int leftZeros = 0;
        // 점수는 음수가 될 수 없어서 0으로 시작해도 안전 ("10"은 답이 0)
        int maxScore = 0;

        // 첫 글자를 넘긴 뒤부터 점수를 재니 왼쪽이 비지 않고,
        // size - 1에서 멈추니 마지막 글자는 오른쪽에 남는다
        for (int i = 0; i < size - 1; i++) {
            // 왼쪽으로 넘어간 0은 점수에 더해지고, 1은 오른쪽 점수에서 빠진다
            if (s.charAt(i) == '0') {
                leftZeros++;
            } else {
                rightOnes--;
            }
            maxScore = Math.max(maxScore, leftZeros + rightOnes);
        }

        return maxScore;
    }

    public static void main(String[] args) {
        MaximumScoreAfterSplittingAString solution = new MaximumScoreAfterSplittingAString();
        System.out.println(solution.maxScore("011101"));
        System.out.println(solution.maxScore("00111"));
        System.out.println(solution.maxScore("1111"));
        System.out.println(solution.maxScore("00"));

    }
}
