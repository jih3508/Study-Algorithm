class Solution:
    def sortedSquares(self, nums: list[int]) -> list[int]:
        """각 수를 제곱한 뒤 정렬해 돌려준다.

                nums: 오름차순으로 정렬된 정수 배열 (음수 포함 가능)
                """
        # 음수가 있으면 제곱 후 순서가 깨지므로 다시 정렬한다
        return sorted([num * num for num in nums])



solution = Solution()
print(solution.sortedSquares([-4, -1, 0, 3, 10]))
print(solution.sortedSquares([-7, -3, 2, 3, 11]))