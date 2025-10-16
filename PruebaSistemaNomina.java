package TuNominaYa_1;

public class PruebaSistemaNomina {
    public static void main(String[] args) {
        // Crear varios empleados
        Empleado[] empleados = new Empleado[5];
        empleados[0] = new EmpleadoAsalariado("Laura", "Gómez", "111-22-3333", 950.00);
        empleados[1] = new EmpleadoPorHoras("Andrés", "López", "222-33-4444", 20.00, 42);
        empleados[2] = new EmpleadoPorComision("Carlos", "Ramírez", "333-44-5555", 5000, 0.06);
        empleados[3] = new EmpleadoBaseMasComision("María", "Fernández", "444-55-6666", 4000, 0.05, 800);
        empleados[4] = new EmpleadoAsalariado("Jorge", "Martínez", "555-66-7777", 1200.00);

        // Crear cuentas asociadas (polimorfismo)
        Cuenta[] cuentas = new Cuenta[empleados.length];
        cuentas[0] = new CuentaNomina("CN-1001", 0, empleados[0]);
        cuentas[1] = new CuentaNomina("CN-1002", 100, empleados[1]);
        cuentas[2] = new CuentaNomina("CN-1003", 200, empleados[2]);
        cuentas[3] = new CuentaNomina("CN-1004", 500, empleados[3]);
        cuentas[4] = new CuentaAhorros("CA-2001", 3000, 0.02);

        // Procesar nómina
        System.out.println("\n===== SISTEMA DE NÓMINA POLIMÓRFICO =====\n");
        for (int i = 0; i < empleados.length; i++) {
            System.out.println(empleados[i].toString());
            if (cuentas[i] instanceof CuentaNomina) {
                ((CuentaNomina) cuentas[i]).pagarNomina();
            }
            System.out.println("Cuenta asociada:");
            System.out.println(cuentas[i].toString());
            System.out.println("---------------------------------------------\n");
        }

        // Aplicar interés a la cuenta de ahorros
        ((CuentaAhorros) cuentas[4]).aplicarInteres();
        System.out.println("Después de aplicar interés a la cuenta de ahorros:");
        System.out.println(cuentas[4].toString());
    }
}
