n=int(input("n:"))
x=float(input("x:"))

s=0
expo=2
den=1
den2=2
aux=2
aux2=3
cont=0
cont2=0
cont3=0
sw=1
signo="+"

for c in range(1,n+1):
    if c==n:
        signo=""
    if sw==1:
        print(x,"**",expo,"/",den,signo,end=" ")
        s=s+((x**expo)/den)
        cont+=1
    else:
        print(x,"**",expo,"/",den2,signo,end=" ")
        s=s+((x**expo)/den2)
        den2+=1
        sw=1
        sw2=1
        while sw2==1:
            for i in range(1,den2+1):
                if den2%i==0:
                    cont2+=1
            if cont2==2:
                sw2=0
                cont2=0
            else:
                den2+=1
                cont2=0
    cont3+=1
    if cont==den:
        sw=0
        cont=0
        den=den+1
    if cont3==aux2:
        cont3=0
        expo+=aux
        aux2+=aux
        aux=aux*(-1)
print()
print("s:",s)