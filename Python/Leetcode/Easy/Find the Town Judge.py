class Solution:
    def findJudge(self, n: int, trust: list[list[int]]) -> int:

        # 번호가 1부터라 n + 1칸을 잡고, 인덱스를 번호 그대로 쓴다
        count = [0] * (n + 1)

        for t in trust:
            # 받은 신뢰 - 준 신뢰를 한 칸에 합친다.
            # 한 번이라도 신뢰를 준 사람은 n - 1에 닿을 수 없다
            count[t[0]] -= 1
            count[t[1]] += 1

        for i in range(1, n + 1):
            # 자기 자신을 신뢰하거나 같은 관계가 두 번 나오는 일이 없어서
            # 받은 신뢰는 최대 n - 1이다.
            # 그래서 n - 1이면 "받은 신뢰 n - 1, 준 신뢰 0"이 동시에 성립한다.
            # n = 1이면 count[1] = 0 = n - 1이라 예외 처리 없이 1이 나온다
            if count[i] == n - 1:
                return i

        return -1




solution = Solution()
print(solution.findJudge(2,  [[1, 2]]))
print(solution.findJudge(3,  [[1, 3], [2, 3]]))
print(solution.findJudge(3,  [[1, 3], [2, 3], [3, 1]]))
