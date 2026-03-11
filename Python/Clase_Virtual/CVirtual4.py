#Leer un entero N y mostrar un patrón triangular de números consecutivos.
#Entrada: 4
#Salida:
#1
#2 3
#4 5 6
#7 8 9 10

n=int(input())
cont=1
cont2=1
for i in range(1,n+1):
    for j in range(1,cont+1):
        print(cont2, end=" ")
        cont2=cont2+1
    cont=cont+1
    print(" ")
