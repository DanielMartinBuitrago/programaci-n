package persona;

public class Main {
    public static void main(String[] args) {
        persona persona1 = new persona("Daka",19);
        persona persona2 = new persona("Ángel",18);
        Boolean resultado;

        persona1.mostrarInformacion();
        resultado= persona1.esMayorDeEdad();
        System.out.println(persona1.esMayorDeEdad());




        persona2.mostrarInformacion();
        resultado= persona1.esMayorDeEdad();
        System.out.println(persona1.esMayorDeEdad());
    }
}
