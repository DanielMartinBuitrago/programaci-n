package cafetera;

public class Cafetera {
    private int CapacidadMaxima;
    private int CapacidadActual;

    public Cafetera(){

    }

    public Cafetera(int CapacidadMaxima, int CapacidadActual) {
        this.CapacidadMaxima = CapacidadMaxima;
        this.CapacidadActual = CapacidadActual;

    }

    public int getCapacidadMaxima() {
        return CapacidadMaxima;
    }
    public void setCapacidadMaxima(int CapacidadMaxima) {
        this.CapacidadMaxima = CapacidadMaxima;
    }
    public int getCapacidadActual() {
        return CapacidadActual;
    }
    public void setCapacidadActual(int CapacidadActual) {
        this.CapacidadActual = CapacidadActual;
    }

    public void ServirCafetera(int pCantidad){
        if (pCantidad> CapacidadActual){
            System.out.println("no puedes servir tanto");
        }else {
            this.CapacidadActual = pCantidad-this.CapacidadActual;
            System.out.println("La capacidad actual es: " + this.CapacidadActual );


        }



    }

    public void RellenarCafetera(int pCantidad){
        if (pCantidad + this.CapacidadActual > this.CapacidadMaxima){
            System.out.println("No se puede rellenar");

        }else {
           this.CapacidadActual= this.CapacidadActual + pCantidad;
            System.out.println("Se ha rellenado la cafetera " + this.CapacidadActual );
        }



    }
}
