while True:
    n=int(input("n:"))
    if n>=0 and n<=1000:
        break

cont=0
b=0

while b*b<=n:
    a=n-(b*b)
    if a>=0 and a<=n:
        cont+=1
    b+=1

print("cont:",cont)