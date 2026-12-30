class Solution:
    def removeDuplicates(self, nums: list[int]) -> int:

        # 첫 번째 값은 항상 남으므로 1번 칸부터 채운다.
        # 0번부터 index - 1번까지 채워져 있어서 index가 곧 개수다.
        index = 1

        for i in range(1, len(nums)):
            # 첫 번째 값은 항상 남으므로 1번 칸부터 채운다.
            # 0번부터 index - 1번까지 채워져 있어서 index가 곧 개수다.
            if nums[i-1] != nums[i]:
                nums[index] = nums[i]
                index += 1

        return index


solution = Solution()
print(solution.removeDuplicates([1, 1, 2]))
print(solution.removeDuplicates([0, 0, 1, 1, 1, 2, 2, 3, 3, 4]))