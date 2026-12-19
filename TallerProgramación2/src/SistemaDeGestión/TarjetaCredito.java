package SistemaDeGestión;

public class TarjetaCredito extends MetodoPago implements Reembolsable {

    private double limiteCredito;

    public TarjetaCredito(String nombreTitular, double saldoInicial, double cupoCredito) {
        super(nombreTitular, saldoInicial);
        this.limiteCredito = cupoCredito;
    }

    @Override
    public boolean procesarPago(double monto) {

        if (monto > 0 && monto <= saldoDisponible + limiteCredito) {

            saldoDisponible -= monto;

            System.out.println("\n--- COBRO CON TARJETA DE CRÉDITO ---");
            System.out.println("Cliente: " + titular);
            System.out.println("Importe cobrado: $" + monto);
            System.out.println("Estado: Transacción aprobada.");
            System.out.println("Balance actual: $" + saldoDisponible);

            return true;

        } else {

            if (monto <= 0) {
                System.out.println("Transacción denegada: el monto debe ser positivo.");
            } else {
                System.out.println("Transacción denegada: excede el límite disponible.");
            }

            return false;
        }
    }

    @Override
    public boolean reembolsar(double cantidad) {

        if (cantidad > 0) {
            saldoDisponible += cantidad;

            System.out.println("\n--- RECIBO DE DEVOLUCIÓN ---");
            System.out.println("Cliente: " + titular);
            System.out.println("Valor acreditado: $" + cantidad);
            System.out.println("Estado: Reembolso aplicado.");
            System.out.println("Nuevo balance: $" + saldoDisponible);

            return true;

        } else {

            System.out.println("Devolución denegada: el valor debe ser mayor a cero.");
            return false;
        }
    }

    public double getLimiteCredito() {
        return limiteCredito;
    }
}
