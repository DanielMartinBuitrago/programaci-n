package producto;

public class Producto {
    private String nombre;
    private float cantidad;
    private float precio;


    public  Producto() {

    }

    public Producto(String nombre, float cantidad, float precio) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.precio = precio; 
    }

    public String getNombre() {

        return nombre;
    }
    public void setNombre(String nombre) {

        this.nombre = nombre;
    }
    public float getCantidad() {

        return cantidad;
    }
    public void setCantidad(float cantidad) {

        this.cantidad = cantidad;
    }
    public float getPrecio() {

        return precio;
    }
    public void setPrecio(float precio) {

        this.precio = precio;
    }

    public void ModificarPrecio(float precio) {
        this.precio = precio;

    }

    public void vender(float pCantidad) {
        if (this.cantidad < pCantidad) {
            System.out.println("El numero de productos sobrepasa el stock " );
        }else{
            this.cantidad= this.cantidad - pCantidad;
            System.out.println("El numero de productos restantes es : " +cantidad );
        }
    }

    public void MostrarInfo(){
        System.out.println("Nombre: "+nombre);
        System.out.println("Cantidad: "+cantidad);
        System.out.println("Precio: "+precio);
    }


}
