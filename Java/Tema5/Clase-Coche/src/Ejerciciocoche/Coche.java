package Ejerciciocoche;

public class Coche {
    private String marca;
    private String modelo;
    private int velocidadMaxima;
    private String EtiquetaEcologica;

    public Coche() {

    }

    public Coche(String marca, String modelo, int velocidadMaxima, String EtiquetaEcologica) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidadMaxima = velocidadMaxima;
        this.EtiquetaEcologica = EtiquetaEcologica;
    }


    public String getMarca() {
        return this.marca;
    }
    public void setMarca(String marca) {
        this.marca = marca;
    }


    public String getModelo() {
        return this.modelo;
    }
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }


    public int getVelocidadMaxima() {
        return this.velocidadMaxima;
    }
    public void setVelocidadMaxima(int velocidadMaxima) {
        this.velocidadMaxima = velocidadMaxima;
    }


    public String getEtiquetaEcologica() {
        return this.EtiquetaEcologica;
    }
    public void setEtiquetaEcologica(String EtiquetaEcologica) {
        this.EtiquetaEcologica = EtiquetaEcologica;
    }

    public void mostrarInformacion() {
        System.out.println("Marca: " + this.getMarca());
        System.out.println("Modelo: " + this.getModelo());
        System.out.println("Etiqueta ecológica " + this.getEtiquetaEcologica());

    }

    public boolean comprobarZBE(String pEtiquetaEcologica) {
        if (pEtiquetaEcologica.equals("0")|| pEtiquetaEcologica.equals("ECO")) {
            return true;
        }
        else  {
            return false;
        }


    }


}
