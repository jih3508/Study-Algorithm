class Solution:
    def pivotIndex(self, nums: list[int]) -> int:
        """
        왼쪽 합과 오른쪽 합이 같은 가장 왼쪽 인덱스를 찾는다. 없으면 -1.
        nums: 정수 배열 (음수 포함 가능)
        """
        # 전체 합만 있으면 오른쪽 합을 매번 다시 더하지 않고 뺄셈으로 구할 수 있다
        total = sum(nums)

        left_sum = 0
        for i, num in enumerate(nums):
            # 피벗 자신은 양쪽 어디에도 속하지 않으므로 num까지 뺀다
            right_sum = total - left_sum - num
            if left_sum == right_sum:
                return i

            # 비교가 끝난 뒤에 더해야 left_sum이 "i의 엄격한 왼쪽 합"으로 유지된다
            left_sum += num

        return -1

solution = Solution()
print(solution.pivotIndex([1, 7, 3, 6, 5, 6]))
print(solution.pivotIndex([1, 2, 3]))
print(solution.pivotIndex([2, 1, -1]))