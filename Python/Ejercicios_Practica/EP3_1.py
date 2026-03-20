while True:
    n=int(input("n:"))
    if n>0:
        break

s=0

#c=0 .... c<n si n=5
#0 1 2 3 4 (5v)
#for c in range(n):

#c=1 ....... c<n n=5
#1 2 3 4 (4v)
#for c in range (1,n):

#c=1 ..... c<n+1 si n=5
#1 2 3 4 5 (5v)
#for c in range(1,n+1)

for c in range(1,n+1):
    s=s+c

print("s:",s)