import sys

intput = sys.stdin.readline

n, t = map(int, input().split())

# 칸 번호가 1부터라서 a[i]를 i번 칸의 이동 칸 수로 맞춤
a = [0] + list(map(int, input().split()))

now = 1

# 앞으로만 이동하므로 t에 닿거나 지나친 순간 결과가 정해짐
while now < t:
    now += a[now]

print("YES" if now == t else "NO")