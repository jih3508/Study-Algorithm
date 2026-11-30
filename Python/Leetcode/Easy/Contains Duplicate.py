class Solution:
    def containsDuplicate(self, nums: list[int]) -> bool:
        """배열에 같은 값이 두 번 이상 나오는지 판단한다.

        nums: 검사할 정수 리스트
        반환: 중복이 하나라도 있으면 True, 모두 다르면 False
        """
        # 조회·삽입이 평균 O(1)이라 이중 반복 O(n^2)이나
        # 정렬 O(n log n)보다 빠르다
        seen = set({})
        for num in nums:
            # add보다 먼저 검사해야 seen에 "이전 원소"만 있는 상태가 유지된다
            # 순서를 바꾸면 방금 넣은 자기 자신과 비교해 항상 True가 된다
            # 중복을 하나 찾는 순간 답이 정해지므로 나머지는 보지 않고 끝낸다
            if num in seen:
                return True
            seen.add(num)

        # 끝까지 왔다면 모든 값이 처음 등장한 값이었다는 뜻
        return False


solution = Solution()
print(solution.containsDuplicate([1, 2, 3, 1]))
print(solution.containsDuplicate([1, 2, 3, 4]))
print(solution.containsDuplicate([1, 2, 3, 4]))