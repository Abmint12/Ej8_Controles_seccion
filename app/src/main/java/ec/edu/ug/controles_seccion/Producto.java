package ec.edu.ug.controles_seccion;
public class Producto {
    private String nombre;
    private int imagenResId;

    public Producto(String nombre, int imagenResId) {
        this.nombre = nombre;
        this.imagenResId = imagenResId;
    }

    public String getNombre() { return nombre; }
    public int getImagenResId() { return imagenResId; }
}