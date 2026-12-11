// y는 -10^4 ~ 10^4로 20001가지라 곱하는 수가 20001 이상이면
// 음수가 섞여도 서로 다른 좌표가 같은 값이 되지 않는다
const encode = (x, y) => x * 20001 + y;

var isPathCrossing = function (path) {
    let x = 0;
    let y = 0;
    // 출발점도 방문한 좌표다 - 빼면 원점으로 돌아오는 경로를 놓친다
    const visited = new Set([encode(x, y)]);

    for (const move of path) {
        switch (move) {
            case 'N': y++; break;
            case 'S': y--; break;
            case 'E': x++; break;
            case 'W': x--; break;
        }
        // 숫자는 값으로 비교되므로 배열 키와 달리 Set에서 바로 찾힌다
        const key = encode(x, y);
        if (visited.has(key)) return true;
        visited.add(key);
    }

    return false;
};

console.log(isPathCrossing("NES"))
console.log(isPathCrossing("NESWW"))
