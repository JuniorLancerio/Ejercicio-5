//Junior Lancerio - 25789

// Clase principal Main
// Inicia el simulador de procesos del sistema operativo.

public class Main {
    public static void main(String[] args) {
        Planificador planificador = new Planificador(); // contiene el daemon inicial
        InterfazUsuario interfaz = new InterfazUsuario();
        MenuController menu = new MenuController(planificador, interfaz);

        menu.iniciarMenu(); // inicia el menú principal
    }
}