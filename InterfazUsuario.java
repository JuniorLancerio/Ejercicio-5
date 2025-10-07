import java.util.List;
import java.util.Scanner;

// Clase InterfazUsuario
// Se encarga de mostrar menús, leer datos y presentar resultados al usuario.

public class InterfazUsuario {

    private Scanner sc = new Scanner(System.in);

    // Muestra el menú principal y devuelve la opción elegida
    public int mostrarMenu() {
        System.out.println("\n==== MENÚ DE PROCESOS ====");
        System.out.println("1. Crear Proceso CPU");
        System.out.println("2. Crear Proceso I/O");
        System.out.println("3. Listar procesos");
        System.out.println("4. Ejecutar todos los procesos");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opción: ");
        return sc.nextInt();
    }

    // Pide los datos para crear un proceso
    public String[] pedirDatosProceso() {
        sc.nextLine(); // limpiar buffer
        System.out.print("Ingrese PID: ");
        String pid = sc.nextLine();
        System.out.print("Ingrese nombre del proceso: ");
        String nombre = sc.nextLine();
        return new String[]{pid, nombre};
    }

    // Muestra todos los procesos registrados
    public void mostrarProcesos(List<Proceso> lista) {
        System.out.println("\nProcesos registrados:");
        for (Proceso p : lista) {
            System.out.println(" - " + p.toString());
        }
    }

    // Muestra los resultados de ejecución
    public void mostrarResultados(List<String> resultados) {
        System.out.println("\n=== Resultados de ejecución ===");
        for (String r : resultados) {
            System.out.println(r);
        }
    }

    // Muestra un mensaje simple
    public void mostrarMensaje(String msg) {
        System.out.println(msg);
    }
}
