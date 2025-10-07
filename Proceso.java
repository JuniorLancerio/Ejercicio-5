// Clase abstracta Proceso
// Representa un proceso genérico del sistema operativo.
// Sirve como clase base para los diferentes tipos de procesos (CPU, I/O, Daemon).

public abstract class Proceso {

    // Atributos
    private int pid;
    private String nombre;

    // Constructor
    public Proceso(int pid, String nombre) {
        this.pid = pid;
        this.nombre = nombre;
    }

    // Getters y Setters
    public int getPid() {
        return pid;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Método abstracto que será implementado por cada tipo de proceso
    public abstract String ejecutar();

    // Muestra información básica del proceso
    @Override
    public String toString() {
        return "PID: " + pid + " | Nombre: " + nombre;
    }

    // Compara procesos según su PID
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Proceso proceso = (Proceso) obj;
        return pid == proceso.pid;
    }
}
