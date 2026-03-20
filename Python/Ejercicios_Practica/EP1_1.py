import math
vx=float(input("vx:"))
vy=float(input("vy:"))
vz=float(input("vz:"))

suma=(vx**2)+(vy**2)+(vz**2)
#suma=(vx*vx)+(vy*vy)+(vz*vz)
v=math.sqrt(suma)
#v= suma**(1/2)

print("v:",v)