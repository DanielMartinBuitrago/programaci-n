package Empleado;

public class Main {
    public static void main(String[] args) {
        Empleado Objempleado = new Empleado("pedro",1500);
        Objempleado.aplicarIncremento(50);
        System.out.println("sueldo:"+Objempleado.getSueldo());
        Objempleado.mostrarDatos();

    }
}
