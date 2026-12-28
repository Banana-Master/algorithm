ISBN = list(input())

s = 0

for i, x in enumerate(ISBN):
    if x != "*":
        if i % 2 == 1:
            s += int(x) * 3
        else:
            s += int(x)

if ISBN.index("*") % 2 == 1:
    w = 3
else:
    w = 1

for n in range(10):
    if (s + n * w) % 10 == 0:
        print(n)