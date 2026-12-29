package guiado;

public class Main {
    public static void main(String[] args) {
        System.out.println("Total: " + Dispositivo.getTotalCreados());

        Dispositivo[] lote = {
                new Dispositivo("API Gateway", "Servidor"),
                new Dispositivo("Switch Core", "Red"),
                new Dispositivo("Sensor CPU", "Telemetria")
        };

        lote[0].cambiarEstado();
        lote[2].setNombre("   ");

        System.out.println("Total: " + Dispositivo.getTotalCreados());
        for (Dispositivo d : lote) {
            System.out.println(d.resumen());
        }
    }
}