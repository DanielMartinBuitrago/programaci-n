Algoritmo cajero_automático
	Definir contraseña Como Caracter
	Definir contador Como Entero
	Definir elegir Como Entero
	Definir saldo Como Entero
	Definir ingresar Como Entero
	Definir retirar Como Entero
	
	saldo=1000
	contador=0
	
	Repetir
		Escribir "contraseña:"
		Leer contraseña
		
		si contraseña="1234" Entonces
			Repetir
				
			
			Escribir "1 Consultar saldo"
			Escribir "2 Ingresar dinero"
			Escribir "3 Retirar dinero"
			Escribir "4 salir"
			
			Leer elegir
			
			Segun elegir Hacer
				1:
					Escribir "tu saldo es :" saldo
				2:
					Leer ingresar
					saldo=saldo+ingresar
					Escribir "el saldo actual es " saldo
				3:
					Leer retirar
					saldo= saldo-retirar
					
					escribir "el saldo actual es " saldo
				4:
					Escribir "has salido"
				De Otro Modo:
					Escribir "error reinicia programa"
					
			Fin Segun
			
		Hasta Que elegir=4
			
		FinSi
		
		contador=contador+1
		
	Hasta Que contraseña="1234" o contador=3
	
	
FinAlgoritmo
