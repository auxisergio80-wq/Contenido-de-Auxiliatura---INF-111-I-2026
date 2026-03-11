#Consigna:
#Leer un número entero positivo N y calcular la suma de los cuadrados de todos los números pares menores o iguales a N.
N=int(input())
suma=0
for i in range (2,N+1):
    if i%2==0 and i<=N:
        suma=suma+(i**2)
print("suma=",suma)
        
