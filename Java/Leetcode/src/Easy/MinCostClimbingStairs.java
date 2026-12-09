package Easy;

public class MinCostClimbingStairs {

    public int minCostClimbingStairs(int[] cost) {

        int size = cost.length;
        // dp[i]: i번 위치에 도착하는 최소 비용, 꼭대기는 i == size
        int[] dp = new int[size + 1];

        // 0번, 1번 칸에서는 공짜로 출발하므로 dp[0] = dp[1] = 0
        for (int i = 2; i <= size; i++) {
            dp[i] = Math.min(dp[i - 1] + cost[i - 1], dp[i - 2] + cost[i - 2]);
        }

        return dp[size];
    }

    public static void main(String[] args) {

        MinCostClimbingStairs solution = new MinCostClimbingStairs();
        System.out.println(solution.minCostClimbingStairs(new int[] {10,15,20}));
        System.out.println(solution.minCostClimbingStairs(new int[] {1,100,1,1,1,100,1,1,100,1}));
        System.out.println(solution.minCostClimbingStairs(new int[] {0,0,1,1}));
        System.out.println(solution.minCostClimbingStairs(new int[] {0,0,0,1}));

    }
}
