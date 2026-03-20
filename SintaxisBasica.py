#Entrada y Tipos de Datos en Python
#Enteros int
a=int(input())
a1=19
res=0
#float
b=float(input("b:"))
#dobule no existe python
#chars y strings
c=input("c:")
#booleano
d=True
e=False
#Impresion de datos
print("a:",a,b,c,"d:",d)
res=a*a1
print(res)
res=a+a1
res=a-a1
res=a1**a
res=a1/a
res=a1//a
palabra="Nombre estudiante"
print(a1//a)
print(palabra)

#Condicionales if
#Identacion
if (a>a1 and a+2==3)or(1>9):
    print("a es mayor a a1")
elif a-a1>res or a1==0:
    print("se siguio el elif")
else:
    print("")
    print("a1 es mayor a a")

#----
n=5
#Estructuras Repetitivas
#FOR
#for i in range(n):
#i=0,i<n,i=i+1
#n=5 -> 0,1,2,3,4 (5v)
#for i in range (1,n+1):
#i=1,i<n+1(6),i=i+1
#n=5 -> 1,2,3,4,5 (5v)
#for i in range(n+1):
#i=0,i<n+1(6),i=i+1
#n=5 -> 0,1,2,3,4,5 (6v)
#for i in range(1,n):
#i=1,i<n,i=i+1
#n=5 -> 1,2,3,4 (4v)
for i in range (1,n+1):
    print("i:",i)
for j in range (1,n+1):
    print("j:",j,end="-")
print()
#while
cont=1
#while a>=0 and or:
while True:
    print("cont:",cont)
    cont=cont+1
    if cont==8:
        break
    #cont+=3
#do while
while True:
    y=int(input("y:"))
    if y >=0:
        break
print("y:",y)