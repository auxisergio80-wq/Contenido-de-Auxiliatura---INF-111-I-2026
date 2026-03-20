while True:
    n=int(input("n:"))
    if n>=0 and n<1024:
        break
binario=0
potencia=1

while n>=2:
    binario=binario+((n%2)*potencia)
    potencia=potencia*10
    n=n//2

binario=binario+(n*potencia)

print("binario:",binario)