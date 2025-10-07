// Clase ProcesoDaemon
// Representa un proceso que corre en segundo plano desde que inicia el sistema.

public class ProcesoDaemon extends Proceso {

    // Constructor
    public ProcesoDaemon(int pid, String nombre) {
        super(pid, nombre);
    }

    // Implementación del método ejecutar()
    @Override
    public String ejecutar() {
        return "[Daemon] " + getNombre() + ": monitoreando el sistema en segundo plano...";
    }

    // Muestra tipo de proceso
    @Override
    public String toString() {
        return "[Daemon] " + super.toString();
    }
}
