public interface Reembolsable {

    boolean reembolsar(double monto);

    default void mostrarPoliticaReembolso() {
        System.out.println("Política de reembolso: 30 días calendario.");
    }
}
