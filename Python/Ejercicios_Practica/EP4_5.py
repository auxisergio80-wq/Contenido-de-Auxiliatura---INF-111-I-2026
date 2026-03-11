# 1, 3, 6, 11, 18, 19, 22, 29, 38, 41, 50, 51 ...
n=int(input())
num=1
primo=2
aux=primo
for i in range(1,n+1):
    print(num,end=" ")
    num=num+aux
    cont=0
    while cont!=2:
        primo+=1
        for j in range(1,primo+1):
            if(primo%j==0):
                cont+=1
        if(cont>2):
            cont=0
    aux=primo%10