#•	Enunciado: Una empresa de remodelaciones necesita automatizar el cálculo de materiales para pintar habitaciones. El programa debe solicitar al usuario el largo, el ancho y el alto de una habitación rectangular (en metros), el precio de un galón de pintura y el rendimiento de dicho galón (cuántos metros cuadrados cubre). El algoritmo debe calcular primero el área total de las cuatro paredes (sin contar techo ni suelo), determinar la cantidad exacta de y finalmente calcular el costo total sumando un 15% adicional por concepto de herramientas y desperdicio de material.
#Entrada: Largo: 5m, Ancho: 4m, Alto: 3m, Precio Galón: $25, Rendimiento: 10m²/gal.
#Salida: Área total: 54m², Galones necesarios: 5.4, Costo final con adicionales: $155.25.

la = float(input("Ingrese el largo (m): "))
an = float(input("Ingrese el ancho (m): "))
al = float(input("Ingrese el alto (m): "))
pre = float(input("Ingrese el precio del galón ($): "))
ren = float(input("Ingrese el rendimiento (m²/gal): "))

# Cálculo del área de las 4 paredes
AT = 2 * (an * al) + 2 * (la * al)
gn = AT / ren
cf = gn * pre * 1.15

print(f"ÁREA TOTAL: {AT:.2f} m²")
print(f"GALONES NECESARIOS: {gn:.2f}")
print(f"COSTO FINAL (+15%): ${cf:.2f}")
