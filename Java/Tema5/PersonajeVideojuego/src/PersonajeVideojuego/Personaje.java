package PersonajeVideojuego;

public class Personaje {
    private  String brawler;
    private String Rareza;
    private int Rango;
    private String ultimate;

    public Personaje(){

    }

    public Personaje(String brawler, String Rareza, int Rango , String ultimate) {
        this.brawler = brawler;
        this.Rareza = Rareza;
        this.Rango = Rango;
        this.ultimate = ultimate;
    }

    public String getBrawler() {
        return brawler;
    }

    public void setBrawler(String brawler) {
        this.brawler = brawler;
    }

    public String getRareza() {
        return Rareza;
    }

    public void setRareza(String Rareza) {
        this.Rareza = Rareza;
    }

    public int getRango() {
        return Rango;
    }

    public void setRango(int Rango) {
        this.Rango = Rango;
    }

    public String getUltimate() {
        return ultimate;
    }

    public void setUltimate(String ultimate) {
        this.ultimate = ultimate;
    }

    public void mostrarInfoPersonaje(){
        System.out.println("Brawler: " + brawler);
        System.out.println("Rareza: " + Rareza);
        System.out.println("Rango: " + Rango);
        System.out.println("Ultimate: " + ultimate);

    }

    public int ModificarRango(){
        this.Rango=Rango+1;
        return this.Rango;
    }

    public void  ExplicacionUltimate(String brawler){
       switch (equals(this.ultimate)){
           case "Leon":
               System.out.println("La ultimate de Leon te hace volverte invisible");
               break;

           case "Mortis":
               System.out.println("La ultimate tira murciélagos");
               break;

           case "Dynamike":
               System.out.println("La ultimate dynamike tira un barril grande de dinamita");
               break;

           case "El PRIMO":
               System.out.println("La ultimate de EL PRIMO salta muy lejos y golpea al suelo con gran fuerza");
               break;
       }
    }






}


