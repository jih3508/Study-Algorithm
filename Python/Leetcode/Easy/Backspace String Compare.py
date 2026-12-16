class Solution:
    def backspaceCompare(self, s: str, t: str) -> bool:
        """
        백스페이스를 모두 적용한 최종 문자열을 만든다.
        str: 입력한 키 순서
        """
        def type_text(string : str) -> str:
            # '#'은 항상 가장 최근 글자를 지우므로 끝에서만 넣고 빼는 스택이면 충분
            stack = []

            for ch in string:
                if ch != '#':
                    stack.append(ch)
                elif stack:
                    # 빈 상태의 '#'은 무시해야 하므로 길이를 먼저 확인
                    stack.pop()

            return ''.join(stack)


        return type_text(s) == type_text(t)


solution = Solution()
print(solution.backspaceCompare("ab#c", "ad#c"))
print(solution.backspaceCompare("ab##", "c#d#"))
print(solution.backspaceCompare("a#c", "b"))
print(solution.backspaceCompare("y#fo##f", "y#f#o##f"))
