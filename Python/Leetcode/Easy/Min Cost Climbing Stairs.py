class Solution:
    def minCostClimbingStairs(self, cost: list[int]) -> int:

        size = len(cost)
        # dp[i]: i번 위치에 도착하는 최소 비용, 꼭대기는 i == size
        dp = [0] * (size + 1)

        # 0번, 1번 칸에서는 공짜로 출발하므로 dp[0] = dp[1] = 0
        for i in range(2, size + 1):
            dp[i] = min(dp[i - 1] + cost[i - 1], dp[i - 2] + cost[i - 2])

        return dp[size]

solution = Solution()
print(solution.minCostClimbingStairs([10,15,20]))
print(solution.minCostClimbingStairs([1,100,1,1,1,100,1,1,100,1]))