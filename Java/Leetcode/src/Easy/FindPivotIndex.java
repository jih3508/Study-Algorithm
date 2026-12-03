package Easy;

public class FindPivotIndex {

    public int pivotIndex(int[] nums) {

        // 전체 합만 있으면 오른쪽 합을 매번 다시 더하지 않고 뺄셈으로 구할 수 있다
        int total = 0;
        for (int num : nums) {
            total += num;
        }

        int leftSum = 0;
        for (int i = 0; i < nums.length; i++) {
            // 피벗 자신은 양쪽 어디에도 속하지 않으므로 nums[i]까지 뺀다
            int rightSum = total - leftSum - nums[i];
            if (leftSum == rightSum) {
                return i;
            }
            // 비교가 끝난 뒤에 더해야 leftSum이 "i의 엄격한 왼쪽 합"으로 유지된다
            leftSum += nums[i];
        }

        return -1;
    }

    public static void main(String[] args) {

        FindPivotIndex soultion = new FindPivotIndex();
        System.out.println(soultion.pivotIndex(new int[]{1, 7, 3, 6, 5, 6}));
        System.out.println(soultion.pivotIndex(new int[]{1, 2, 3}));
        System.out.println(soultion.pivotIndex(new int[]{2, 1, -1}));
    }
}
