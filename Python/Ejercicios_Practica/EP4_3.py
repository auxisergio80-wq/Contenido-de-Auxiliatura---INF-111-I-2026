# 1, 3, 2, 6, 4, 9, 6, 12, 9, 15, 12, 18, 16, 21, 20, 24, 25 ..
n=int(input())
num1=1
num2=3
aux=1
sw=1
cont=1
for i in range(1,n+1):
    if sw==1:
        print(num1,end=" ")
        num1=num1+aux
        cont+=1
        if(cont==2):
            cont=0
            aux+=1
        sw=0
    else:
        print(num2,end=" ")
        num2=num2+3
        sw=1
    