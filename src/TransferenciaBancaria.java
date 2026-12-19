
public class TransferenciaBancaria extends MetodoPago {

    private static final double COMISION_FIJA = 1.50;

    // Constructor
    public TransferenciaBancaria(String titular, double saldo) {
        super(titular, saldo);
    }

    // Sobrescritura del metodo de pago
    @Override
    public boolean procesarPago(double monto) {

        System.out.println("\n--- PAGO POR TRANSFERENCIA BANCARIA ---");
        System.out.println("Titular: " + titular);
        System.out.println("Monto solicitado: $" + monto);

        if (monto <= 0) {
            System.out.println("Pago rechazado: monto inválido.");
            return false;
        }

        double total = monto + COMISION_FIJA;

        System.out.println("Comisión bancaria: $" + COMISION_FIJA);
        System.out.println("Costo total: $" + total);

        if (saldoDisponible < total) {
            System.out.println("Pago rechazado: fondos insuficientes.");
            return false;
        }

        saldoDisponible = saldoDisponible - total;

        System.out.println("Transferencia realizada correctamente.");
        System.out.println("Nuevo saldo: $" + saldoDisponible);

        return true;
    }
}

