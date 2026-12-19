
public class Main {

    public static void main(String[] args) {

        // 1. CREACIÓN DE MÉTODOS DE PAGO

        MetodoPago tarjeta = new TarjetaCredito(
                "Carlos Mena", 500.00, 1000.00);

        MetodoPago transferencia = new TransferenciaBancaria(
                "Ana López", 800.00);

        // Arreglo polimórfico
        MetodoPago[] metodos = {tarjeta, transferencia};

        System.out.println("\n===== SISTEMA DE GESTIÓN DE PAGOS =====");

        System.out.println("Total de métodos creados: "
                + MetodoPago.totalMetodosCreados);


        // 2. PAGOS EN USD

        System.out.println("\n===== PAGOS EN USD =====");

        for (int i = 0; i < metodos.length; i++) {
            metodos[i].procesarPago(100.00);
        }


        // 3. PAGO EN MONEDA EXTRANJERA

        System.out.println("\n===== PAGO MULTIMONEDA =====");

        tarjeta.procesarPago(50.00, "EUR");


        // 4. GESTIÓN DE REEMBOLSOS

        System.out.println("\n===== GESTIÓN DE REEMBOLSOS =====");

        for (int i = 0; i < metodos.length; i++) {

            if (metodos[i] instanceof Reembolsable) {

                System.out.println("\nMétodo: Tarjeta de Crédito");

                Reembolsable reembolso =
                        (Reembolsable) metodos[i];

                reembolso.mostrarPoliticaReembolso();

                reembolso.reembolsar(50.00);

            } else {

                System.out.println("\nMétodo: Transferencia Bancaria");

                System.out.println(
                        "Este método no admite reembolsos.");
            }
        }


        // 5. ESTADO FINAL DE LOS MÉTODOS DE PAGO

        System.out.println("\n===== ESTADO FINAL =====");

        for (int i = 0; i < metodos.length; i++) {

            System.out.println("\nTitular: "
                    + metodos[i].getTitular());

            System.out.println("ID de auditoría: "
                    + metodos[i].getIdAuditoria());

            System.out.println("Saldo disponible: $"
                    + metodos[i].getSaldoDisponible());
        }

        System.out.println("\nTotal de métodos creados: "
                + MetodoPago.totalMetodosCreados);

        System.out.println("\nFin del programa.");
    }
}

