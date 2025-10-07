// Clase ProcesoIO
// Representa un proceso que depende de operaciones de entrada/salida.

public class ProcesoIO extends Proceso {

    // Constructor
    public ProcesoIO(int pid, String nombre) {
        super(pid, nombre);
    }

    // Implementación del método ejecutar()
    @Override
    public String ejecutar() {
        return "[I/O] " + getNombre() + " ejecutando: esperando dispositivo de E/S...";
    }

    // Muestra tipo de proceso
    @Override
    public String toString() {
        return "[I/O] " + super.toString();
    }
}
