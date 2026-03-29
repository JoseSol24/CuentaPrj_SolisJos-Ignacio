import java.util.ArrayList;
import java.util.Scanner;

public class PrincipalCuenta {
    private static ArrayList<Cuenta> listaCuentas = new ArrayList<>();
    private static Cuenta cuentaActual = null;
    private static Scanner leer = new Scanner(System.in);

    public static void main(String[] args) {
        String opcion = "";
        do {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Crear cuenta");
            System.out.println("2. Consultar cantidad de cuentas");
            System.out.println("3. Listar todas las cuentas");
            System.out.println("4. Seleccionar cuenta actual");
            System.out.println("5. Asignar nombre a la cuenta actual");
            System.out.println("6. Depositar");
            System.out.println("7. Retirar");
            System.out.println("8. Consultar saldo");
            System.out.println("9. Consultar estado completo");
            System.out.println("10. Salir");
            System.out.print("Opción: ");

            opcion = leer.nextLine();

            switch (opcion) {
                case "1": crearCuenta(); break;
                case "2": System.out.println("Cuentas creadas: " + listaCuentas.size()); break;
                case "3": listarCuentas(); break;
                case "4": seleccionarCuenta(); break;
                case "5": asignarNombre(); break;
                case "6": realizarDeposito(); break;
                case "7": realizarRetiro(); break;
                case "8": 
                    if (verificarSeleccion()) System.out.println("Saldo actual: ₡" + cuentaActual.retirar(0)); 
                    break;
                case "9": 
                    if (verificarSeleccion()) System.out.println(cuentaActual.toString()); 
                    break;
                case "10": System.out.println("Saliendo..."); break;
                default: System.out.println("Opción inválida.");
            }
        } while (!opcion.equals("10"));
    }

    private static void crearCuenta() {
        System.out.print("Nombre: ");
        String nombre = leer.nextLine().trim();
        System.out.print("Saldo Inicial: ");
        double saldo = Double.parseDouble(leer.nextLine());

        if (nombre.isEmpty()) {
            listaCuentas.add(new Cuenta(saldo));
        } else {
            listaCuentas.add(new Cuenta(nombre, saldo));
        }
        System.out.println("Cuenta creada.");
    }

    private static void listarCuentas() {
        if (listaCuentas.isEmpty()) {
            System.out.println("No hay cuentas.");
        } else {
            for (int i = 0; i < listaCuentas.size(); i++) {
                System.out.println("[" + i + "] " + listaCuentas.get(i).toString());
            }
        }
    }

    private static void seleccionarCuenta() {
        listarCuentas();
        if (listaCuentas.isEmpty()) return;
        System.out.print("Índice: ");
        int idx = Integer.parseInt(leer.nextLine());
        if (idx >= 0 && idx < listaCuentas.size()) {
            cuentaActual = listaCuentas.get(idx);
            System.out.println("Cuenta seleccionada.");
        } else {
            System.out.println("Índice inválido.");
        }
    }

    private static void asignarNombre() {
        if (verificarSeleccion()) {
            System.out.print("Nuevo nombre: ");
            cuentaActual.setNombreCuentaHabiente(leer.nextLine());
            System.out.println("Nombre actualizado.");
        }
    }

    private static void realizarDeposito() {
        if (verificarSeleccion()) {
            System.out.print("Monto: ");
            double monto = Double.parseDouble(leer.nextLine());
            System.out.println("Nuevo saldo: ₡" + cuentaActual.depositar(monto));
        }
    }

    private static void realizarRetiro() {
        if (verificarSeleccion()) {
            System.out.print("Monto: ");
            double monto = Double.parseDouble(leer.nextLine());
            double  saldoAnterior= cuentaActual.getSaldo();
            double  saldoPosterior = cuentaActual.retirar(monto);
            
            if (saldoPosterior == saldoAnterior){
                System.out.println("No hay saldo suficiente para realizar el retiro, intente de nuevo.");
            }else {
                System.out.println("Retiro éxitoso. Nuevo saldo: ₡" + saldoPosterior );
            }
        }
    }

    private static boolean verificarSeleccion() {
        if (cuentaActual == null) {
            System.out.println("Error: Seleccione una cuenta primero.");
            return false;
        }
        return true;
    }
}