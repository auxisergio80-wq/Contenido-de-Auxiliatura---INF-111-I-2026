#•	Enunciado: Diseña un algoritmo que permita al usuario ingresar los tres ángulos internos de un triángulo. Primero, el programa debe validar que la suma de los tres ángulos sea exactamente igual a 180 grados; si no es así, debe mostrar un error. Si es válido, debe determinar si el triángulo es "Rectángulo" (si tiene un ángulo de exactamente 90 grados), "Obtusángulo" (si uno de sus ángulos es mayor a 90 grados) o "Acutángulo" (si los tres ángulos son menores a 90 grados).
#Entrada: Ángulo 1: 100, Ángulo 2: 40, Ángulo 3: 40.
#Salida: "Triángulo Válido: Obtusángulo".

while(True):
    a1=int(input())
    a2=int(input())
    a3=int(input())
    if((a1+a2+a3)==180):
        break
if(a1==90 or a2==90 or a3==90):
    print("Es Rectangulo")
else:
    if(a1>90 or a2>90 or a3>90):
        print("Es Obtusangulo")
    else:
        if(a1<90 or a2<90 or a3<90):
            print("Es Acutangulo")