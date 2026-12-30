package Easy;

public class RemoveDuplicatesFromSortedArray {

    public int removeDuplicates(int[] nums) {

        // 첫 번째 값은 항상 남으므로 1번 칸부터 채운다.
        // 0번부터 index - 1번까지 채워져 있어서 index가 곧 개수다.
        int index = 1;

        for (int i = 1; i < nums.length; i++) {
            // 정렬돼 있어서 바로 앞 값과 다르면 처음 나온 값이다.
            // index는 i를 앞지르지 않아 아직 비교하지 않은 값을 덮어쓰지 않는다.
            if (nums[i - 1] != nums[i]) {
                nums[index++] = nums[i];
            }
        }

        return index;
    }

    public static void main(String[] args) {
        RemoveDuplicatesFromSortedArray solution = new RemoveDuplicatesFromSortedArray();
        System.out.println(solution.removeDuplicates(new int[]{1, 1, 2}));
        System.out.println(solution.removeDuplicates(new int[]{0, 0, 1, 1, 1, 2, 2, 3, 3, 4}));

    }
}
