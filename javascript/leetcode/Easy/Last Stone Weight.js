const { MaxPriorityQueue } = require('@datastructures-js/priority-queue');

var lastStoneWeight = function(stones) {
    // 매 턴 가장 무거운 두 개가 필요하므로 최대 힙
    // JS에는 내장 힙이 없어서 LeetCode가 제공하는 MaxPriorityQueue를 쓴다
    const heap = new MaxPriorityQueue();
    for (const stone of stones) {
        heap.enqueue(stone);
    }

    // 두 개 이상 남아 있을 때만 부딪칠 수 있다
    while (heap.size() > 1) {
        const heavier = heap.dequeue();
        const lighter = heap.dequeue();

        // 같으면 둘 다 사라지고, 다르면 차이만큼 남은 돌이 다시 경쟁에 들어간다
        if (heavier !== lighter) {
            heap.enqueue(heavier - lighter);
        }
    }

    // 마지막 충돌에서 둘 다 부서지면 힙이 비어 있다
    return heap.isEmpty() ? 0 : heap.front();
};

console.log(lastStoneWeight( [2, 7, 4, 1, 8, 1]))
console.log(lastStoneWeight( [1]))
