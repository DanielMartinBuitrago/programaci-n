import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        int numero1;
        Scanner input = new Scanner(System.in);
        numero1 = input.nextInt();
        do {
            
        }
        while (numero1>=0);
        System.out.println(media(numero1));
    }
    public static int media(int a){
        int suma=0;
        int contador=0;
        while (a >=0){
            suma=a+a;
            contador++;
        }
        int resultado=suma/contador;
        return resultado;
    }
}
