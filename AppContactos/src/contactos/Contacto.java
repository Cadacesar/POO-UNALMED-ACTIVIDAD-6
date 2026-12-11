package contactos;

public class Contacto {
    private String nombre;
    private long numero;

    public Contacto(String nombre, long numero) {
        this.nombre = nombre;
        this.numero = numero;
    }

    public String getNombre() {
        return nombre;
    }

    public long getNumero() {
        return numero;
    }

    public void setNumero(long numero) {
        this.numero = numero;
    }

    @Override
    public String toString() {
        return "Nombre contacto: " + nombre + " - Número contacto: " + numero + "\n";
    }
}