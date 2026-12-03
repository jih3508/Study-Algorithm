var pivotIndex = function(nums) {

    // 전체 합만 있으면 오른쪽 합을 매번 다시 더하지 않고 뺄셈으로 구할 수 있다
    const total = nums.reduce((sum, num) => sum + num, 0);

    let leftSum = 0;
    for (let i = 0; i < nums.length; i++) {
        // 피벗 자신은 양쪽 어디에도 속하지 않으므로 nums[i]까지 뺀다
        const rightSum = total - leftSum - nums[i];
        if (leftSum === rightSum) {
            return i;
        }
        // 비교가 끝난 뒤에 더해야 leftSum이 "i의 엄격한 왼쪽 합"으로 유지된다
        leftSum += nums[i];
    }

    return -1;
};

console.log(pivotIndex([1, 7, 3, 6, 5, 6]))
console.log(pivotIndex([1, 2, 3]))
console.log(pivotIndex([2, 1, -1]))
