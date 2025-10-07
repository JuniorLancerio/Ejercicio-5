// Clase ProcesoCPU
// Representa un proceso intensivo en uso de CPU, como compilaciones o renderizado.

public class ProcesoCPU extends Proceso {

    // Constructor
    public ProcesoCPU(int pid, String nombre) {
        super(pid, nombre);
    }

    // Implementación del método ejecutar()
    @Override
    public String ejecutar() {
        return "[CPU] " + getNombre() + " ejecutando: cálculo intensivo completado.";
    }

    // Muestra tipo de proceso
    @Override
    public String toString() {
        return "[CPU] " + super.toString();
    }
}
