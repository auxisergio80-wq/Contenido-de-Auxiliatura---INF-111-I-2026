#Leer dos enteros A y B. Mostrar todos los múltiplos de A menores o iguales a B y contar cuántos son.
#Entrada: 3 20
#Salida:
#3 6 9 12 15 18
#Cantidad: 6

while True:
    A=int(input())
    B=int(input())
    if(A<=B):
        break
cont=0
Aaux=A
while A<=B:
    print(A, end =" ") #3 +6 +9
    A=A+Aaux
    cont=cont+1

print(cont)
    
