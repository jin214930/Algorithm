import sys

input = sys.stdin.readline

def solve():
    n = int(input())

    for i in range(1, 10):
        print(f'{n} * {i} = {n * i}')

solve()
