class Solution:
    def timeRequiredToBuy(self, tickets: list[int], k: int) -> int:

        target = tickets[k]
        count = 0

        for index, value in enumerate(tickets):
            # k 앞(k 포함)은 매 바퀴 k보다 먼저 사므로 최대 target장.
            # k 뒤는 마지막 바퀴에서 k가 끝나 차례가 오지 않으므로 최대 target - 1장.
            limit = target if index <= k else target - 1
            count += min(value, limit)

        return count


solution = Solution()
print(solution.timeRequiredToBuy([2, 3, 2], 2))
print(solution.timeRequiredToBuy([5, 1, 1, 1], 0))