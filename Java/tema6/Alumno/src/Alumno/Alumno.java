package Alumno;

public class Alumno {
    private int nota;


    public Alumno() {}
    public Alumno(int nota) {
        this.nota = nota;
    }

    public int getNota() {return this.nota;}

    public void setNota(double nota) {
        if (nota > 0 && nota < 100) {
            System.out.println("Alumno: nota=" + nota);
        }else{
            System.out.println("Tu nota no es valida" );
        }
    }
}