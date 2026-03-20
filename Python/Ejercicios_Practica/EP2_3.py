c=input("c:")

if (c>='A' and c<='Z') or (c>='a' and c<='z'):
    if c>='A' and c<='Z':
        tipo="MAYUSCULA"
    else:
        tipo="minuscula"
    if c=='A' or c=='E' or c=='I' or c=='O' or c=='U' or c=='a' or c=='e' or c=='i' or c=='o' or c=='u':
        letra="vocal"
    else:
        letra="consonante"
    
    print(tipo,letra)
    
else:
    print("Entrada Invalida")
