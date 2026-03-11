#Ejercicio 1
#Leer un número entero positivo N y calcular la suma de los cuadrados de todos los números pares menores o iguales a N.
#Entrada: 6
#alida: 56
#(2² + 4² + 6² = 4 + 16 + 36)
N=int(input())
suma=0
for i in range (2,N+1):
    if(i%2==0):
        suma=suma+i**2
print(suma)
