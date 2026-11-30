package Easy;

import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicate {

    public boolean containsDuplicate(int[] nums) {

        // 조회·삽입이 평균 O(1)이라 이중 반복 O(n^2)이나 정렬 O(n log n)보다 빠르다
        Set<Integer> seen = new HashSet<>();


        for (int num : nums){
            // add보다 먼저 검사해야 seen에 "이전 원소"만 있는 상태가 유지된다
            // 순서를 바꾸면 방금 넣은 자기 자신과 비교해 항상 true가 된다
            // 중복을 하나 찾는 순간 답이 정해지므로 나머지는 보지 않고 끝낸다
            if(seen.contains(num)) return  true;
            seen.add(num);
        }

        // 끝까지 왔다면 모든 값이 처음 등장한 값이었다는 뜻
        return false;
    }

    public static void main(String[] args) {

        ContainsDuplicate solution = new ContainsDuplicate();
        System.out.println(solution.containsDuplicate(new int[]{1, 2, 3, 1}));
        System.out.println(solution.containsDuplicate(new int[]{1, 2, 3, 4}));
        System.out.println(solution.containsDuplicate(new int[]{1, 1, 1, 3, 3, 4, 3, 2, 4, 2}));

    }
}
