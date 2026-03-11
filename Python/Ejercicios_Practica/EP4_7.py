#1,1,1,2,1,2,3,1,2,3,4,5,1,2,3,4,5,6,7,8.....
n=int(input())
fibo1=1
fibo2=0
num=1
for i in range(1,n+1):
    print(num,end=" ")
    if(num==fibo1+fibo2):
        fibo3=fibo1+fibo2
        fibo1=fibo2
        fibo2=fibo3
        num=1
    else:
        num+=1
