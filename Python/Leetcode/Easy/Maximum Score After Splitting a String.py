class Solution:
    def maxScore(self, s: str) -> int:

        # 아직 아무것도 왼쪽으로 넘기지 않았으니 1은 전부 오른쪽에 있다
        right_ones = 0
        for char in s:
            right_ones += 1 if char == '1' else 0

        left_zeros = 0
        # 점수는 음수가 될 수 없어서 0으로 시작해도 안전 ("10"은 답이 0)
        max_score = 0

        # 첫 글자를 넘긴 뒤부터 점수를 재니 왼쪽이 비지 않고,
        # size - 1에서 멈추니 마지막 글자는 오른쪽에 남는다
        for i in range(len(s) - 1):
            if s[i] == '0':
                left_zeros += 1
            else:
                right_ones -= 1

            max_score = max(max_score, left_zeros + right_ones)

        return max_score

solution = Solution()
print(solution.maxScore("011101"))
print(solution.maxScore("00111"))
print(solution.maxScore("1111"))
print(solution.maxScore("00"))