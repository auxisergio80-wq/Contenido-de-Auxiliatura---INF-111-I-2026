#La serie de fibonacie 0 1 1 2 3 5 (7) 8 13 21.......
# a=-1 b=1 c=a+b
# a=b b=c
# n 
num = int(input("Ingrese un número: "))
a = 0
b = 1
while b < num:
    a, b = b, a + b
if num == 0 or b == num:
    print("Pertenece a la secuencia de Fibonacci")
else:
    print("No pertenece a la secuencia de Fibonacci")