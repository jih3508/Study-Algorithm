class Solution:
    def merge(self, nums1: list[int], m: int, nums2: list[int], n: int) -> None:

        i, j = m - 1, n - 1
        k = m + n - 1

        # 빈칸이 뒤에 있으므로 큰 값부터 뒤에서 채운다
        # 남은 빈칸 수는 항상 j + 1개라 안 읽은 nums1 값을 덮어쓰지 않음
        # nums2가 끝나면 남은 nums1 값은 이미 제자리라 j만 검사
        while j >= 0:
            # m = 0이거나 nums1을 먼저 다 쓴 경우 때문에 i >= 0을 먼저 확인
            if i >= 0 and nums1[i] > nums2[j]:
                nums1[k] = nums1[i]
                i -= 1
            else:
                nums1[k] = nums2[j]
                j -= 1
            k -= 1


solution = Solution()
solution.merge([1, 2, 3, 0, 0, 0], 3, [2, 5, 6], 3)
solution.merge([1], 1, [], 0)
solution.merge([0], 0, [1], 1)