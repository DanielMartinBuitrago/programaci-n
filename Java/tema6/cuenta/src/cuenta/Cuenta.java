package cuenta;

public class Cuenta {
    public int saldo;


    public Cuenta() {

    }


    public Cuenta(int saldo) {
        this.saldo = saldo;
    }

    public int getSaldo() {
        return saldo;
    }

    public void setSaldo(int saldo) {
        if (saldo > 0) {
            System.out.println("Tienes este saldo: " + saldo);
        }else {
            System.out.println("Saldo negativo");
        }
        this.saldo = saldo;
    }

    public void MostrarSaldo() {
        System.out.println("Saldo: " + this.saldo);
    }
}
