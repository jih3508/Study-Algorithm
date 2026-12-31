var input = require('fs').readFileSync(__dirname+'/test.txt').toString().trim().split("\n");
//const input = require('fs').readFileSync(0, 'utf-8').trim().split('\n');

const [n, t] = input[0].split(' ').map(Number);

// 칸 번호가 1부터라서 a[i]를 i번 칸의 이동 칸 수로 맞춤
const a = [0, ...input[1].split(' ').map(Number)];

let now = 1;
// 앞으로만 이동하므로 t에 닿거나 지나친 순간 결과가 정해짐
while (now < t) {
    now += a[now];
}

console.log(now === t ? 'YES' : 'NO');
