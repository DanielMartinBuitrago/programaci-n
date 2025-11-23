package ejercicio_semaforo;

public class Main {
    public static void main(String[] args) {
    semaforo semaforo = new semaforo();

    semaforo.setColor("R");
    System.out.println(semaforo.getColor());
    String colorNuevo= semaforo.CambiarColor(semaforo.getColor());
    System.out.println(colorNuevo);


    semaforo.setColor("A");
    semaforo.setColor("V");



    }
}
