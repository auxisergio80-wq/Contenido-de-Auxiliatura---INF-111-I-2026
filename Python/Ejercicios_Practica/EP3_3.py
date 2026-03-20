while True:
    n=int(input("n:"))
    if n>=0:
        break

f=1

for c in range (1,n+1):
    f=f*c

print("f:",f)