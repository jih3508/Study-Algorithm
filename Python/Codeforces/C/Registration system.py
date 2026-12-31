import sys
from collections import defaultdict


intput = sys.stdin.readline

n = int(intput())

# 이름별 요청 횟수를 기억해 두면 name1부터 다시 찾지 않아도 된다
names = defaultdict(int)
output = []

for _ in range(n):
    name = input().strip()
    names[name] += 1
    count = names[name]

    if count == 1:
        output.append("OK")
    else:
        # 첫 요청은 번호 없이 등록되므로 붙일 번호는 횟수보다 1 작다
        output.append(name + str(count - 1))

print("\n".join(output))
