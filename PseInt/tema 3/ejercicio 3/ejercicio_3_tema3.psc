Algoritmo ejercicio_3_tema3
	
	//Variables
	Definir nota Como Entero
	Escribir "dime una nota"
	leer nota
	
	//Condición
	Segun nota Hacer
		0,1,2,3,4:
			Escribir "insuficiente"
		5:
			Escribir "suficiente"
		6:
			Escribir "bien"
		7,8:
			Escribir "notable"
		9,10:	
			Escribir "sobresaliente"
		De Otro Modo:
			Escribir "numero no válido"
	Fin Segun
	
FinAlgoritmo
