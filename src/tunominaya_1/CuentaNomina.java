package tunominaya_1;

public class CuentaNomina extends Cuenta {
    private final Empleado empleado;

    public CuentaNomina(String numeroCuenta, double saldoInicial, Empleado empleado) {
        super(numeroCuenta, saldoInicial);
        this.empleado = empleado;
    }

    @Override
    public void depositar(double cantidad) {
        if (cantidad > 0) saldo += cantidad;
    }

    @Override
    public boolean retirar(double cantidad) {
        if (cantidad > 0 && cantidad <= saldo) {
            saldo -= cantidad;
            return true;
        }
        return false;
    }

    public void pagarNomina() {
        depositar(empleado.ingresos());
    }

    @Override
    public String toString() {
        return String.format("Cuenta Nomina de %s %s\n%s",
                empleado.obtenerPrimerNombre(),
                empleado.obtenerApellidoPaterno(),
                super.toString());
    }
}
