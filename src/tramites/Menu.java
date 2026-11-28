package tramites;

import tramites.enums.EstatusTramite;
import tramites.enums.TipoTramite;

import java.util.List;
import java.util.Scanner;

public class Menu {
    private final OficinaGubernamental oficina;
    private final Scanner scanner;

    public Menu(OficinaGubernamental oficina) {
        this.oficina = oficina;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        int opcion;
        do {
            mostrarOpciones();
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1:
                    registrarTramiteCLI();
                    break;
                case 2:
                    consultarEstatusCLI();
                    break;
                case 3:
                    listarPorTipoCLI();
                    break;
                case 4:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }
        } while (opcion != 4);
    }

    private void mostrarOpciones() {
        System.out.println("\n=== OFICINA GUBERNAMENTAL - GESTIÓN DE TRÁMITES ===");
        System.out.println("1. Registrar nuevo trámite");
        System.out.println("2. Consultar estado de un trámite por folio");
        System.out.println("3. Visualizar trámites por tipo");
        System.out.println("4. Salir");
    }

    private void registrarTramiteCLI() {
        System.out.println("\n--- Nuevo Trámite ---");
        System.out.print("Nombre de la persona: ");
        String nombre = scanner.nextLine().trim();

        TipoTramite tipo = seleccionarTipoTramite();
        EstatusTramite estatus = seleccionarEstatusTramite();

        Tramite registrado = oficina.registrarTramite(nombre, tipo, estatus);
        System.out.println("Trámite registrado exitosamente con folio: " + registrado.getFolio());
    }

    private void consultarEstatusCLI() {
        System.out.println("\n--- Consultar Estatus ---");
        int folio = leerEntero("Ingrese el folio de 5 dígitos a buscar: ");

        Tramite encontrado = oficina.buscarPorFolio(folio);
        if (encontrado != null) {
            System.out.println("Trámite encontrado:");
            System.out.println(encontrado);
        } else {
            System.out.println("No existe ningún trámite registrado con el folio " + folio + ".");
        }
    }

    private void listarPorTipoCLI() {
        System.out.println("\n--- Listar Trámites por Tipo ---");
        TipoTramite tipoSeleccionado = seleccionarTipoTramite();

        List<Tramite> resultados = oficina.obtenerTramitesPorTipo(tipoSeleccionado);

        if (resultados.isEmpty()) {
            System.out.println("No hay trámites registrados para: " + tipoSeleccionado.getDescripcion());
        } else {
            System.out.println("\nListado de " + tipoSeleccionado.getDescripcion() + " (ordenado por folio):");
            for (Tramite t : resultados) {
                System.out.println(t);
            }
        }
    }

    private TipoTramite seleccionarTipoTramite() {
        while (true) {
            System.out.println("Seleccione el tipo de trámite:");
            System.out.println("  1. Licencia de conducir");
            System.out.println("  2. Permiso para negocio");
            System.out.println("  3. Pago de predial");
            int seleccion = leerEntero("Opción: ");

            switch (seleccion) {
                case 1: return TipoTramite.LICENCIA_CONDUCIR;
                case 2: return TipoTramite.PERMISO_NEGOCIO;
                case 3: return TipoTramite.PAGO_PREDIAL;
                default: System.out.println("Selección inválida. Elija 1, 2 o 3.");
            }
        }
    }

    private EstatusTramite seleccionarEstatusTramite() {
        while (true) {
            System.out.println("Seleccione el estatus inicial:");
            System.out.println("  1. PENDIENTE");
            System.out.println("  2. ATENDIDO");
            int seleccion = leerEntero("Opción: ");

            switch (seleccion) {
                case 1: return EstatusTramite.PENDIENTE;
                case 2: return EstatusTramite.ATENDIDO;
                default: System.out.println("Selección inválida. Elija 1 o 2.");
            }
        }
    }

    private int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor ingrese un número entero.");
            }
        }
    }
}
