num=int(input())

if num>=-1000 and num <=1000:
    if num==0:
        print("Cero")
    else:
        if num>0:
            print("Positivo")
        else:
            print("Negativo")
else:
    print("Numero fuera de rango")