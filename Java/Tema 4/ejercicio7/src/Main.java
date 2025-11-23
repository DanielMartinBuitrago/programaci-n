import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner Myobj = new Scanner(System.in);
        int numero;
        int resultado=1;
        int contador=0;

        System.out.println("dime un número");

        numero = Myobj.nextInt();

        while (contador<numero){
            contador=contador+1;
            resultado=resultado*contador;
            System.out.println(resultado);
        }



    }
}
