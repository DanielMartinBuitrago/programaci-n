package ejercicio_semaforo;

public class semaforo {
    private String color;

    public semaforo() {

    }

    public semaforo(String color) {
        this.color = color;

    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
    public String CambiarColor(String pcolor) {
        String resultado = pcolor;
        switch (pcolor) {
            case "R":
                resultado = "A";
                break;
            case "A":
                resultado = "V";
                break;
            case "V":
                resultado = "R";
                break;
            default:
                resultado = "Error";

        }
        return resultado;
    }
}
