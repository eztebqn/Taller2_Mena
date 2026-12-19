
public abstract class MetodoPago {

    protected String titular;
    protected double saldoDisponible;
    protected final String idAuditoria;

    public static int totalMetodosCreados;

    // Inicializador estatico
    static {
        totalMetodosCreados = 0;
        System.out.println("[AUDITORÍA SISTEMA] Módulo de Métodos de Pago inicializado formalmente.");
    }

    // Inicializador de instancia
    {
        totalMetodosCreados++;

        String codigo = "" + totalMetodosCreados;

        while (codigo.length() < 8) {
            codigo = "0" + codigo;
        }

        idAuditoria = "AUD-" + codigo;

        System.out.println("[AUDITORÍA] Método creado: "
                + totalMetodosCreados + " | ID: " + idAuditoria);
    }

    // Constructor
    public MetodoPago(String titular, double saldo) {
        this.titular = titular;
        this.saldoDisponible = saldo;
    }

    // Metodo abstracto
    public abstract boolean procesarPago(double monto);

    // Sobrecarga para pagos en diferentes monedas
    public boolean procesarPago(double monto, String moneda) {

        double tasa = 1.0;

        if (moneda.equalsIgnoreCase("EUR")) {
            tasa = 1.10;
        } else if (moneda.equalsIgnoreCase("MXN")) {
            tasa = 0.055;
        }

        double montoUSD = monto * tasa;

        System.out.println("\n--- CONVERSIÓN DE MONEDA ---");
        System.out.println("Moneda original: " + moneda);
        System.out.println("Monto original: " + monto);
        System.out.println("Tasa aplicada: " + tasa);
        System.out.println("Monto convertido a USD: " + montoUSD);

        return procesarPago(montoUSD);
    }

    // Getters
    public String getTitular() {
        return titular;
    }

    public double getSaldoDisponible() {
        return saldoDisponible;
    }

    public String getIdAuditoria() {
        return idAuditoria;
    }
}
