var timeRequiredToBuy = function(tickets, k) {

    const target = tickets[k];
    // 초깃값 0이 없으면 tickets[0]이 min을 거치지 않고 그대로 더해진다
    return tickets.reduce((count, t, i) => {
        // k 앞(k 포함)은 매 바퀴 k보다 먼저 사므로 최대 target장.
        // k 뒤는 마지막 바퀴에서 k가 끝나 차례가 오지 않으므로 최대 target - 1장.
        const limit = i <= k ? target : target - 1;
        return count + Math.min(t, limit);
    }, 0);
};

console.log(timeRequiredToBuy([2, 3, 2], 2))
console.log(timeRequiredToBuy([5, 1, 1, 1], 0))
