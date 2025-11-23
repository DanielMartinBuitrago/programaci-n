import java.util.Scanner;

public class Main {

    public static void TablaMultiplicar(int numero ){
      for ( int i = 1; i <=10 ; i++ ){
          System.out.println( numero +"x"+i + "=" + numero * i );
      }

    }


    public static void main(String[] args) {
        Scanner numero = new Scanner(System.in);
        System.out.print("Ingresa el numero: ");
        int numero1 = numero.nextInt();
        TablaMultiplicar(numero1);




    }
}
