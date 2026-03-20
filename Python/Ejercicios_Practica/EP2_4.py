la1=int(input("la1:"))
la2=int(input("la2:"))
la3=int(input("la3:"))

if la1>la2 and la1>la3:
    if la2+la3>la1:
        if la2==la3:
            print("Triangulo isoceles")
        else:
            print("Triangulo escaleno")
    else:
        print("No forma un triangulo")
else:
    if la2>la1 and la2>la3:
        if la1+la3>la2:
            if la1==la3:
                print("Triangulo isoceles")
            else:
                print("Triangulo escaleno")
        else:
            print("No forma un triangulo")
    else:
        if la3>la1 and la3>la2:
            if la1+la2>la3:
                if la1==la2:
                    print("Triangulo isoceles")
                else:
                    print("Triangulo escaleno")
            else:
                print("No forma un triangulo")
        else:
            print("Triangulo equilatero")