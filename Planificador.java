import java.util.ArrayList;
import java.util.List;

// Clase Planificador
// Administra los procesos del sistema y los ejecuta usando polimorfismo.

public class Planificador {

    // Lista general de procesos
    private List<Proceso> procesos;

    // Constructor: crea el daemon desde el inicio
    public Planificador() {
        procesos = new ArrayList<>();
        procesos.add(new ProcesoDaemon(0, "System Daemon"));
    }

    // Agrega un proceso nuevo a la lista
    public void agregarProceso(Proceso p) {
        procesos.add(p);
    }

    // Devuelve la lista de procesos
    public List<Proceso> getProcesos() {
        return procesos;
    }

    // Ejecuta todos los procesos y devuelve los resultados
    public List<String> ejecutarProcesos() {
        List<String> resultados = new ArrayList<>();
        for (Proceso p : procesos) {
            resultados.add(p.ejecutar());
        }
        return resultados;
    }
}
