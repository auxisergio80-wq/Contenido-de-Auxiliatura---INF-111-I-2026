n=int(input("n:"))
x=float(input("x:"))

s=0
expo=3
den=1
cont=0
signo="+"

for c in range(1,n+1):
    if c==n:
        signo=""
    print(x,"**",expo,"/",den,signo,end=" ")
    s=s+((x**expo)/den)
    cont+=1
    expo+=3
    if cont==den:
        den+=1
        cont=0
print()
print("s:",s)