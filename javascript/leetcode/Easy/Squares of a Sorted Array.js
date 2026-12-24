var sortedSquares = function(nums) {
    const size = nums.length;

    let [left, right] = [0, size - 1];
    let result = Array(size);

    // 가장 큰 제곱값은 항상 양끝 중 하나 — 그래서 뒤에서부터 채운다
    for (let i = size - 1; i >= 0 ; i--) {
        const leftSquare = nums[left] * nums[left];
        const rightSquare = nums[right] * nums[right];

        // 같으면 어느 쪽을 먼저 넣어도 결과가 같다
        if (leftSquare > rightSquare) {
            result[i] = leftSquare;
            left++;
        } else {
            result[i] = rightSquare;
            right--;
        }
    }

    return result;
};

console.log(sortedSquares([-4, -1, 0, 3, 10]));
console.log(sortedSquares([-7, -3, 2, 3, 11]));
