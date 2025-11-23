package producto;

public class Main {
    public static void main(String[] args) {
        Producto Objproducto = new Producto("casa",15,10);
        Objproducto.setPrecio(15);
        System.out.println("Precio: "+Objproducto.getPrecio());
        Objproducto.vender(12);
        Objproducto.MostrarInfo();

    }

}
