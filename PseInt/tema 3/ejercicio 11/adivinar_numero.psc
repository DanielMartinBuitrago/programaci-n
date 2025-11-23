Algoritmo adivinar_numero
	Definir num1 Como Entero
	Definir azar1 Como Entero
	Definir intentos Como Entero
	
	intentos=1
	
	Leer num1
	
	azar1 = aleatorio(1,50)
	
	Escribir azar1
	
	
	
	Repetir
		Si num1=azar1 Entonces
			Escribir "has acertado"
			intentos=5
		SiNo
			Si num1 > azar1 Entonces
				Escribir  "el numero es mayor"
			SiNo
				Escribir "el numero es menor"
				
			FinSi
			Leer num1
		FinSi
		
		intentos=intentos+1
		
	Hasta Que intentos=6
	
FinAlgoritmo
