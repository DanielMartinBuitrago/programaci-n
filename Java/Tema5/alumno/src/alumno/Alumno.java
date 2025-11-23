package alumno;

public class Alumno {
    private String nombre;
    private int nota;

    public Alumno() {

    }

    public Alumno(String nombre, int nota) {
        this.nombre = nombre;
        this.nota = nota;

    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getNota() {
        return nota;
    }

    public void setNota(int nota) {
        this.nota = nota;
    }

    public Boolean esAprobado() {
        if (this.nota >5 ) {
            return true;
        } else {
            return false;
        }


    }

    public void MostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Nota: " + nota);
    }


}
