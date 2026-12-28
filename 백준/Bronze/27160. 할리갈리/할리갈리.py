N = int(input())

d = {}

for i in range(N):
    fruit, count = input().split()
    d[fruit] = d.get(fruit, 0) + int(count)

print("YES" if 5 in d.values() else "NO")