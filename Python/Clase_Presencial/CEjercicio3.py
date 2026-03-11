#Imprimir los N primeros primos
n=int(input("ingrese un numero:"))
cont=0
p=True
num=2
while p:
    cont2=0
    for i in range(1,num+1):
        if num%i == 0:
            cont2=cont2+1
    if cont2 == 2:
        cont=cont+1
        print(num,end=" ")
    if cont==n:
        p=False
    num=num+1
