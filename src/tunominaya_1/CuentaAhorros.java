package tunominaya_1;

public class CuentaAhorros extends Cuenta {
    private final double tasaInteres;

    public CuentaAhorros(String numeroCuenta, double saldoInicial, double tasaInteres) {
        super(numeroCuenta, saldoInicial);
        this.tasaInteres = tasaInteres;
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

    public void aplicarInteres() {
        saldo += saldo * tasaInteres;
    }

@Override
public String toString() {
    return String.format("Cuenta de Ahorros\nTasa de interes: %.2f%%\n%s",
            tasaInteres * 100, super.toString());
    }
}
