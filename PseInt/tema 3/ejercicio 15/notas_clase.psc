Algoritmo notas_clase
	Definir alumnos Como Entero
	definir nota Como Entero
	Definir contador Como Entero
	Definir max Como Entero
	definir min Como Entero
	Definir aprobados Como Entero
	Definir total Como Entero
	
	min=10
	max=0
	contador=0
	aprobados=0
	
	Escribir "dime alumnos"
	Leer alumnos
	
	Repetir
		
		Escribir "dime la nota"
		Leer nota
		
		total=total+nota
		
		si nota>0 Entonces
			
		
			si max<nota Entonces
			max=nota 
			FinSi
		
			si min>nota Entonces
			min=nota 
			FinSi
		
			si nota>=5 Entonces
			aprobados=aprobados+1
			FinSi
		
		FinSi
		
		media = total/alumnos
		
	Hasta Que contador=alumnos o nota<0
	
	
	Escribir "la media es" media
	Escribir "la mejor nota es " max
	Escribir "la peor nota es " min
	Escribir "el numero de aprobados es " aprobados
	
FinAlgoritmo
