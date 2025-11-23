Algoritmo factorial
	Definir numero1 Como Entero
	Definir multiplicacion Como Entero
	Definir resultado Como Entero
	Definir resultadofinal Como Entero
	
	multiplicacion=1
	
	
	Leer numero1
	
	Mientras multiplicacion<numero1 Hacer
		
		resultado= numero1*(numero1-1)
		resultadofinal=resultado+resultado
		multiplicacion=multiplicacion+1
		
		
	Fin Mientras
	
	Escribir "el resultado es = " resultadofinal
	
FinAlgoritmo
