Algoritmo ejercicio_mixto
	Definir numero1 Como Real
	definir numero2 Como real
	Definir caracter1 Como caracter
	Definir caracter2 Como caracter
	Definir caracter3 Como caracter
	Definir suma Como Real
	Definir numeromayor Como logico
	Definir numeromenor Como logico
	Definir numeroigual Como logico
	Definir numerodistinto como logico
	definir resultado Como Caracter
	Definir resultadofinal Como Caracter
	
	Leer numero1
	Leer numero2
	leer caracter1
	Leer caracter2
	Leer caracter3
	
	suma= numero1+numero2
	
	numeromayor = numero1>numero2
	numeromenor = numero1<numero2
	numeroigual = numero1=numero2
	numerodistinto = numero1 <> numero2
	
	resultado = Concatenar (caracter1,caracter2)
	
	resultadofinal = Concatenar(resultado,caracter3)
	
	
	
	
	
	
	
	Escribir "la suma da" suma
	
	
	Escribir "el numero 1 es mayor = " numeromayor "el numero 1 es menor = " numeromenor "el numero es igual = " numeroigual "el numero es distinto =" numerodistinto
	
	Escribir " el resultado es " resultadofinal
	
FinAlgoritmo
