n=int(input("n:"))
x=float(input("x:"))

s=0
fibo1=-1
fibo2=1
den=1
aux=2
aux2=2
cont=0
signo="+"

for c in range(1,n+1):
    fibo3=fibo1+fibo2
    print(x,"**",fibo3,"/",den,signo,end=" ")
    s=s+((x**fibo3)/den)
    fibo1=fibo2
    fibo2=fibo3
    cont+=1
    if cont==aux2:
        den+=aux
        aux2+=aux
        aux=aux*(-1)
        cont=0
print()
print("s:",s)