import java.util.List;

// Clase MenuController
// Controlador que conecta la vista (InterfazUsuario) con el modelo (Planificador).

public class MenuController {

    private Planificador planificador;
    private InterfazUsuario interfaz;

    // Constructor
    public MenuController(Planificador planificador, InterfazUsuario interfaz) {
        this.planificador = planificador;
        this.interfaz = interfaz;
    }

    // Inicia el ciclo del menú principal
    public void iniciarMenu() {
        int opcion;
        do {
            opcion = interfaz.mostrarMenu();
            procesarOpcion(opcion);
        } while (opcion != 5);
    }

    // Ejecuta las acciones según la opción seleccionada
    private void procesarOpcion(int opcion) {
        switch (opcion) {
            case 1:
                String[] datosCPU = interfaz.pedirDatosProceso();
                ProcesoCPU pCPU = new ProcesoCPU(Integer.parseInt(datosCPU[0]), datosCPU[1]);
                planificador.agregarProceso(pCPU);
                interfaz.mostrarMensaje("Proceso CPU creado con éxito.");
                break;

            case 2:
                String[] datosIO = interfaz.pedirDatosProceso();
                ProcesoIO pIO = new ProcesoIO(Integer.parseInt(datosIO[0]), datosIO[1]);
                planificador.agregarProceso(pIO);
                interfaz.mostrarMensaje("Proceso I/O creado con éxito.");
                break;

            case 3:
                interfaz.mostrarProcesos(planificador.getProcesos());
                break;

            case 4:
                List<String> resultados = planificador.ejecutarProcesos();
                interfaz.mostrarResultados(resultados);
                break;

            case 5:
                interfaz.mostrarMensaje("Saliendo del sistema...");
                break;

            default:
                interfaz.mostrarMensaje("Opción inválida.");
        }
    }
}
