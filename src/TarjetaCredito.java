
public class TarjetaCredito extends MetodoPago implements Reembolsable {

    private double limiteCredito;

    // Constructor
    public TarjetaCredito(String titular, double saldo, double limite) {
        super(titular, saldo);
        this.limiteCredito = limite;
    }

    // Sobrescritura del metodo de pago
    @Override
    public boolean procesarPago(double monto) {

        System.out.println("\n--- PAGO CON TARJETA DE CRÉDITO ---");
        System.out.println("Titular: " + titular);
        System.out.println("Monto solicitado: $" + monto);

        if (monto <= 0) {
            System.out.println("Pago rechazado: monto inválido.");
            return false;
        }

        if (monto > saldoDisponible + limiteCredito) {
            System.out.println("Pago rechazado: límite de crédito superado.");
            return false;
        }

        saldoDisponible = saldoDisponible - monto;

        System.out.println("Pago aprobado correctamente.");
        System.out.println("Saldo restante: $" + saldoDisponible);

        return true;
    }

    // Implementacion del reembolso
    @Override
    public boolean reembolsar(double monto) {

        System.out.println("\n--- REEMBOLSO CON TARJETA ---");

        if (monto <= 0) {
            System.out.println("Reembolso rechazado: monto inválido.");
            return false;
        }

        saldoDisponible = saldoDisponible + monto;

        System.out.println("Reembolso realizado correctamente.");
        System.out.println("Comprobante de reintegro: $" + monto);
        System.out.println("Saldo actualizado: $" + saldoDisponible);

        return true;
    }

    // Getter
    public double getLimiteCredito() {
        return limiteCredito;
    }
}

