import heapq


class Solution:
    def lastStoneWeight(self, stones: list[int]) -> int:
        """
        가장 무거운 돌 두 개를 반복해서 부딪친 뒤 남은 돌의 무게를 반환.
        stones: 각 돌의 무게 (모두 양의 정수). 힙으로 쓰면서 제자리에서 바뀐다.
        반환: 마지막 남은 돌의 무게, 남은 돌이 없으면 0
        """
        # 매 턴 가장 무거운 두 개가 필요하므로 최대 힙
        # 3.14부터 생긴 _max 함수를 써서 음수 변환 없이 꺼낸 값을 그대로 쓴다
        heapq.heapify_max(stones)

        # 두 개 이상 남아 있을 때만 부딪칠 수 있다
        while len(stones) > 1:
            heavier = heapq.heappop_max(stones)
            lighter = heapq.heappop_max(stones)

            # 같으면 둘 다 사라지고, 다르면 차이만큼 남은 돌이 다시 경쟁에 들어간다
            if heavier != lighter:
                heapq.heappush_max(stones, heavier - lighter)

        # 마지막 충돌에서 둘 다 부서지면 힙이 비어 있다
        return stones[0] if stones else 0



solution = Solution()
print(solution.lastStoneWeight([2, 7, 4, 1, 8, 1]))
print(solution.lastStoneWeight([1]))
print(solution.lastStoneWeight([2, 2]))