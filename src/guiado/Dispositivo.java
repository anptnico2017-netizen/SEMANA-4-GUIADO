package guiado;
import java.util.StringJoiner;

public class Dispositivo {
    private static int contador = 0;
    private final int id;
    private String nombre;
    private String tipo;
    private boolean activo;

    public Dispositivo(String nombre, String tipo) {
        this.id = ++contador;
        setNombre(nombre);
        setTipo(tipo);
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.isBlank()) {
            this.nombre = nombre.strip();
        }
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public void cambiarEstado() {
        activo = !activo;
    }

    public String resumen() {
        StringJoiner joiner = new StringJoiner(" | ");
        joiner.add("ID " + id);
        joiner.add(nombre);
        joiner.add(tipo);
        joiner.add(activo ? "ACTIVO" : "INACTIVO");
        return joiner.toString();
    }

    public static int getTotalCreados() {
        return contador;
    }
}
