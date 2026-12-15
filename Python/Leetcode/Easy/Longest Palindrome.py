class Solution:
    def longestPalindrome(self, s: str) -> int:

        # 영문자는 ASCII 128 안에 들어가므로 Map 대신 배열로 바로 센다
        counter = [0] * 128

        for alpha in s:
            counter[ord(alpha)] += 1

        length = 0
        has_odd = False

        for i in range(128):
            # 홀수 개여도 짝수만큼은 양쪽에 쓸 수 있다 (3개 -> 2개 사용)
            length += (counter[i] // 2) * 2

            if counter[i] % 2 == 1:
                has_odd = True

        # 가운데 자리는 하나뿐이라 홀수 글자가 몇 개든 +1은 한 번만
        return length + 1 if has_odd else length

solution = Solution()
print(solution.longestPalindrome("abccccdd"))
print(solution.longestPalindrome("a"))