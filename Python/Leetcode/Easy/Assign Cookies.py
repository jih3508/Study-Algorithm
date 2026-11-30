class Solution:
    def findContentChildren(self, g: list[int], s: list[int]) -> int:

        # 둘 다 오름차순이어야 작은 쿠키를 덜 까다로운 아이부터 맞춰 볼 수 있다
        g.sort()
        s.sort()

        count, g_index, s_index = 0, 0, 0

        # 아이와 쿠키 중 한쪽이 바닥나면 더 만족시킬 방법이 없다
        while g_index < len(g) and s_index < len(s):
            # 조건을 만족하는 가장 작은 쿠키를 바로 준다
            # 더 큰 쿠키는 뒤의 까다로운 아이를 위해 남겨 두는 게 손해가 없다
            if g[g_index] <= s[s_index]:
                count += 1
                g_index += 1

            # 조건을 만족하는 가장 작은 쿠키를 바로 준다
            # 더 큰 쿠키는 뒤의 까다로운 아이를 위해 남겨 두는 게 손해가 없다
            s_index += 1

        return count

solution = Solution()
print(solution.findContentChildren([1, 2, 3], [1, 1]))
print(solution.findContentChildren([1, 2], [1, 2, 3]))