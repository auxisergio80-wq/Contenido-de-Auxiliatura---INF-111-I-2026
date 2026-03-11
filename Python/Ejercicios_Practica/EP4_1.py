#0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 3, 5, 2, 3, 3 ...
n=int(input())
serie1=0
fibo1=-1
fibo2=1
serie2=0
serie3=0
cont=0
sw=1
for i in range(1,n+1):
    if sw==1:
        print(serie1,end=" ")
        cont+=1
        if(cont==serie1+1):
            cont=0
            sw=2
    elif sw==2:
        serie2=fibo1+fibo2
        print(serie2,end=" ")
        fibo1=fibo2
        fibo2=serie2
        cont+=1
        if(cont==serie1+1):
            serie1+=1
            cont=0
            sw=3
    elif sw==3:
        facto=1
        for j in range(1,serie3+1):
            facto=facto*j
        print(facto,end=" ")
        serie3+=1
        sw=1
