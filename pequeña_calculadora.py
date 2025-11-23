print("=== Calculadora Básica en Python ===")

# Entrada de datos
num1 = float(input("Ingresa el primer número: "))
operacion = input("Ingresa la operación (+, -, *, /): ")
num2 = float(input("Ingresa el segundo número: "))

# Lógica de la calculadora
if operacion == "+":
    resultado = num1 + num2
elif operacion == "-":
    resultado = num1 - num2
elif operacion == "*":
    resultado = num1 * num2
elif operacion == "/":
    if num2 != 0:
        resultado = num1 / num2
    else:
        resultado = "Error: división por cero"
else:
    resultado = "Operación no válida"

# Resultado
print("Resultado:", resultado)