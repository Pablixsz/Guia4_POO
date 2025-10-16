package tunominaya_1;

import javax.swing.JOptionPane;

public class PruebaSistemaNomina {
    public static void main(String[] args) {
        // Crear varios empleados
        Empleado[] empleados = new Empleado[5];
        empleados[0] = new EmpleadoAsalariado("Laura", "Gomez", "111-22-3333", 950.00);
        empleados[1] = new EmpleadoPorHoras("Andres", "Lopez", "222-33-4444", 20.00, 42);
        empleados[2] = new EmpleadoPorComision("Carlos", "Ramírez", "333-44-5555", 5000, 0.06);
        empleados[3] = new EmpleadoBaseMasComision("Maria", "Fernandez", "444-55-6666", 4000, 0.05, 800);
        empleados[4] = new EmpleadoAsalariado("Jorge", "Martinez", "555-66-7777", 1200.00);

        // Crear cuentas asociadas (polimorfismo)
        Cuenta[] cuentas = new Cuenta[empleados.length];
        cuentas[0] = new CuentaNomina("CN-1001", 0, empleados[0]);
        cuentas[1] = new CuentaNomina("CN-1002", 100, empleados[1]);
        cuentas[2] = new CuentaNomina("CN-1003", 200, empleados[2]);
        cuentas[3] = new CuentaNomina("CN-1004", 500, empleados[3]);
        cuentas[4] = new CuentaAhorros("CA-2001", 3000, 0.02);

        // Mostrar encabezado del sistema
        JOptionPane.showMessageDialog(null, "===== SISTEMA DE NÓMINA POLIMÓRFICO =====");

        // Variable para acumular toda la salida
        StringBuilder salida = new StringBuilder();

        // Procesar nómina
        for (int i = 0; i < empleados.length; i++) {
            salida.append("Empleado ").append(i + 1).append(":\n")
                  .append(empleados[i].toString()).append("\n");

            if (cuentas[i] instanceof CuentaNomina cuentaNomina) {
                cuentaNomina.pagarNomina();
            }

            salida.append("Cuenta asociada:\n")
                  .append(cuentas[i].toString())
                  .append("\n---------------------------------------------\n\n");
        }

        // Mostrar información general de nómina
        JOptionPane.showMessageDialog(null, salida.toString(), "Resumen de Nómina", JOptionPane.INFORMATION_MESSAGE);

        // Aplicar interés a la cuenta de ahorros
        ((CuentaAhorros) cuentas[4]).aplicarInteres();

        // Mostrar resultado después de aplicar interés
        JOptionPane.showMessageDialog(null,
                "Después de aplicar interés a la cuenta de ahorros:\n" + cuentas[4].toString(),
                "Cuenta de Ahorros Actualizada",
                JOptionPane.INFORMATION_MESSAGE);

        // Mensaje final
        JOptionPane.showMessageDialog(null, "Proceso de nómina completado con éxito.", "Fin del Sistema", JOptionPane.PLAIN_MESSAGE);
    }
}

