package cilindro;

public class Cilindro {
    private double radio;
    private double altura;

    public  Cilindro() {

    }

    public  Cilindro(float radio, float altura) {
        this.radio = radio;
        this.altura = altura;
    }

    public double getRadio() {
        return radio;
    }
    public void setRadio(float radio) {
        this.radio = radio;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(float altura) {
        this.altura = altura;
    }

    public double calcularVolumen() {
        double volumen;
        volumen= Math.PI * (radio*radio)*altura;
        System.out.println("Volumen: "+volumen);
        return volumen;
    }

    public double calcularArea() {
        double area;
        area= 2 * Math.PI * (radio*radio);
        System.out.println("Área: "+area);
        return area;
    }


    public void MostrarMedidas() {
        System.out.println(radio+","+altura);
        System.out.println("area"+ calcularArea());
        System.out.println("volumen"+ calcularVolumen());
    }
}
