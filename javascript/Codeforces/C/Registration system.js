var input = require("fs").readFileSync(__dirname + "/test.txt", "utf8").trim().split(/\s+/);
//const input = require("fs").readFileSync(0, "utf8").trim().split(/\s+/);

const n = Number(input[0]);

// 이름별 요청 횟수를 기억해 두면 name1부터 다시 찾지 않아도 된다
const names = new Map();

const output = [];
for (let i = 1; i <= n; i++) {
    const name = input[i];
    const count = (names.get(name) || 0) + 1;
    names.set(name, count);

    if (count === 1) {
        output.push("OK");
    } else {
        // 첫 요청은 번호 없이 등록되므로 붙일 번호는 횟수보다 1 작다
        output.push(name + (count - 1));
    }
}

console.log(output.join("\n"));
