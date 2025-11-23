package alumno;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Alumno alumno1 = new Alumno("juan", 9);
        Alumno alumno2 = new Alumno("pedro", 8);
        boolean resultado;
        boolean resultado1;

        alumno1.MostrarInformacion();
        resultado= alumno1.esAprobado();
        System.out.println(resultado);

          alumno2.MostrarInformacion();

        resultado1= alumno2.esAprobado();
        System.out.println(resultado1);





    }
}
