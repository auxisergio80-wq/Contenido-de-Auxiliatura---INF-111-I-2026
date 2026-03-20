while True:
    n=int(input("n:"))
    if n>=0:
        #n>=2 si entra 1 o 0 no son primos
        break

cont=0

#1,2,3,4,5,6,7,8
#2.......(7)n-1
#n=11
#1,2,3,4,5,6,7,8,9,10,11 / 11/2=5.5 -> 5
#n=24
#1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19,20,21,22,23,24
#2.....(n//2)+1
for c in range(1,n+1):
    if n%c==0:
        cont+=1

if cont==0:
    print(n," es un numero Primo")
else:
    print(n," No es un numero Primo")

