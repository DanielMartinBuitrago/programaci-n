Algoritmo completo
	Definir ejemplos Como caracter
	Definir mes Como Entero
	Definir resultado Como Entero
	Definir precio Como Entero
	
	precio=5
	
	
	Escribir "Aquí puedes ver un ejemplo de una estructura condicional y una repetitiva"
	Escribir "Si quieres ver un ejemplo de una estructura repetitiva pulsa 1, sino pulsa 2 para ver una condicional"
	
	Leer ejemplos
	
	Segun ejemplos Hacer
		"1":
			
			Para mes=1 Hasta 12 Con Paso 1 Hacer
					resultado=resultado+precio
					precio = precio*2
					
			Fin Para
				
			Escribir resultado
				
				
		"2":
			Escribir "hola"
		
		De Otro Modo:
			Escribir "Reinicia para ver el otro ejemplo"
	Fin Segun
	
FinAlgoritmo
