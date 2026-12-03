package Easy;

import java.util.Collections;
import java.util.PriorityQueue;

public class LastStoneWeight {

    public int lastStoneWeight(int[] stones) {

        // 매 턴 가장 무거운 두 개가 필요하므로 최대 힙
        // 음수 변환 대신 역순 비교자를 써서 꺼낸 값을 그대로 쓴다
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());
        for (int stone : stones) {
            heap.offer(stone);
        }

        // 두 개 이상 남아 있을 때만 부딪칠 수 있다
        while (heap.size() > 1) {
            int heavier = heap.poll();
            int lighter = heap.poll();

            // 같으면 둘 다 사라지고, 다르면 차이만큼 남은 돌이 다시 경쟁에 들어간다
            if (heavier != lighter) {
                heap.offer(heavier - lighter);
            }
        }

        // 마지막 충돌에서 둘 다 부서지면 힙이 비어 있다
        return heap.isEmpty() ? 0 : heap.peek();
    }

    public static void main(String[] args) {

        LastStoneWeight solution = new LastStoneWeight();
        System.out.println(solution.lastStoneWeight(new int[]{2, 7, 4, 1, 8, 1}));
        System.out.println(solution.lastStoneWeight(new int[]{1}));
        System.out.println(solution.lastStoneWeight(new int[]{2, 2}));

    }
}
