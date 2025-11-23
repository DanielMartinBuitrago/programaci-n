import java.util.Scanner;

public class Main {

    public static int parimpar(int numero1){
        if (numero1%2==0){
            System.out.println("par");


        }else {
            System.out.println("impar");
        }
        return numero1;

    }


    public static void main(String[] args) {
        Scanner numero1 = new Scanner(System.in);
        System.out.println("Ingrese el valor de la parimpar: ");
        int numero = numero1.nextInt();

        System.out.println(parimpar(numero));

    }
}
