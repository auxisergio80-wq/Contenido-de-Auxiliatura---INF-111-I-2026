n=int(input("n:"))
x=float(input("x:"))

s=0
expo=2
aux=1
den=1
cont=0
signo="+"

for c in range(1,n+1):
    if c==n:
        signo=""
    print(x,"**",expo,"/",den,signo,end=" ")
    s=s+((x**expo)/den)
    den+=2
    cont+=1
    if cont==expo:
        expo=expo+aux
        aux=aux*(-1)
        cont=0
print()
print("s:",s)