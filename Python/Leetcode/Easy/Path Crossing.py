def encode(x: int, y: int) -> int:
    """좌표를 정수 하나로 합친다.

    y는 -10^4 ~ 10^4로 20001가지라 곱하는 수가 20001 이상이면
    음수가 섞여도 서로 다른 좌표가 같은 값이 되지 않는다.
    """
    return x * 20001 + y


class Solution:
    def isPathCrossing(self, path: str) -> bool:
        """경로가 이미 밟은 좌표를 다시 밟는지 확인한다.

        path: 'N', 'S', 'E', 'W'로 이루어진 이동 문자열
        """
        x, y = 0, 0
        # 출발점도 방문한 좌표다 - 빼면 원점으로 돌아오는 경로를 놓친다
        visited: set[int] = {encode(x, y)}

        for move in path:
            match move:
                case 'N': y += 1
                case 'S': y -= 1
                case 'E': x += 1
                case 'W': x -= 1

            key = encode(x, y)
            if key in visited:
                return True
            visited.add(key)

        return False

soltion = Solution()
print(soltion.isPathCrossing("NES"))
print(soltion.isPathCrossing("NESWW"))