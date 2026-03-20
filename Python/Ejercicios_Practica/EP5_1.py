n=int(input("n:"))

s=0
par=2
signo="+"

for c in range(1,n+1):
    if c==n:
        signo=""
    print(par,signo,end=" ")
    s=s+par
    par=par+2
print()
print("s=",s)