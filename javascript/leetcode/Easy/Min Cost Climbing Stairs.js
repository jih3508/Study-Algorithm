var minCostClimbingStairs = function(cost) {

    const size = cost.length;
    // dp[i]: i번 위치에 도착하는 최소 비용, 꼭대기는 i == size
    let dp = Array(size + 1).fill(0);

    // 0번, 1번 칸에서는 공짜로 출발하므로 dp[0] = dp[1] = 0
    for (let i = 2; i <= size ; i++) {
        dp[i] = Math.min(cost[i - 1] + dp[i - 1], cost[i - 2] + dp[i - 2])
    }

    return dp[size];
};

console.log(minCostClimbingStairs([10,15,20]));
console.log(minCostClimbingStairs([1,100,1,1,1,100,1,1,100,1]));
