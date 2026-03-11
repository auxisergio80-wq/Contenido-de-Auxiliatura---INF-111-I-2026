#•	Enunciado: Una universidad otorga becas basadas en un análisis socioeconómico y académico. El sistema debe solicitar el promedio del alumno (0-10), su edad y sus ingresos familiares mensuales. Para obtener la beca completa, el alumno debe tener un promedio mayor o igual a 9.5 Y ser menor de 25 años. Si no cumple eso, puede obtener una beca parcial si su promedio es mayor a 8.5 O si sus ingresos familiares son menores a $500 mensuales.
#Entrada: Promedio: 8.7, Edad: 20, Ingresos: $450.
#Salida: "Beca Parcial Asignada" (Criterio: Ingresos bajos o promedio suficiente).

pro=float(input())
ed=int(input())
ing=int(input())
if(pro>=9.5 and ed<25):
    print("Tienes beca completa")
else:
    if(pro>8.5 or ing<500):
        print("Tienes beca parcial")
    else:
        print("no hay beca")