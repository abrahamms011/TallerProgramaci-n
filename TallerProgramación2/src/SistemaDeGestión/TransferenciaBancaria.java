package SistemaDeGestión;

public class TransferenciaBancaria extends MetodoPago {

    private static final double COMISION_FIJA = 1.50;

    public TransferenciaBancaria(String nombreTitular, double saldoInicial) {
        super(nombreTitular, saldoInicial);
    }

    @Override
    public boolean procesarPago(double monto) {

        if (monto <= 0) {
            System.out.println("Operación cancelada: monto no válido.");
            return false;
        }

        double importeFinal = monto + COMISION_FIJA;

        if (saldoDisponible >= importeFinal) {

            saldoDisponible -= importeFinal;

            System.out.println("\n--- PAGO POR TRANSFERENCIA BANCARIA ---");
            System.out.println("Cliente: " + titular);
            System.out.println("Monto nominal: $" + monto);
            System.out.println("Recargo fijo: $" + COMISION_FIJA);
            System.out.println("Total descontado: $" + importeFinal);
            System.out.println("Estado: Transferencia exitosa.");
            System.out.println("Balance actual: $" + saldoDisponible);

            return true;

        } else {

            System.out.println("Operación cancelada: no hay fondos suficientes.");
            return false;
        }
    }
}