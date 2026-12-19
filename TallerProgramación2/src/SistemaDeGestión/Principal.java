package SistemaDeGestión;

public class Principal {

    public static void main(String[] args) {

        TarjetaCredito miTarjeta = new TarjetaCredito("Abraham Maita", 500.00, 1200.00);
        TransferenciaBancaria miTransferencia = new TransferenciaBancaria("Lissbeth Salinas", 950.00);

        MetodoPago[] listaPagos = {miTarjeta, miTransferencia};

        System.out.println("\n--- CANTIDAD DE INSTRUMENTOS CREADOS ---");
        System.out.println(MetodoPago.totalMetodosCreados);

        System.out.println("\n--- EJECUCIÓN DE PAGOS EN USD ---");
        for (int i = 0; i < listaPagos.length; i++) {
            listaPagos[i].procesarPago(180.00);
        }

        System.out.println("\n--- EJECUCIÓN DE PAGO MULTIMONEDA ---");
        miTarjeta.procesarPago(60.00, "EUR");

        System.out.println("\n--- VERIFICACIÓN DE REEMBOLSOS ---");
        for (int i = 0; i < listaPagos.length; i++) {
            if (listaPagos[i] instanceof Reembolsable) {
                Reembolsable devolucion = (Reembolsable) listaPagos[i];
                devolucion.mostrarPoliticaReembolso();
                devolucion.reembolsar(45.00);
            } else {
                System.out.println("El instrumento de " + listaPagos[i].getTitular()
                        + " no admite reembolsos en la plataforma.");
            }
        }

        System.out.println("\n--- ESTADO FINAL DE CUENTAS ---");
        for (int i = 0; i < listaPagos.length; i++) {
            System.out.println("Cliente: " + listaPagos[i].getTitular());
            System.out.println("Saldo disponible final: $" + listaPagos[i].getSaldoDisponible());
        }

        System.out.println("\nTotal de métodos registrados: " + MetodoPago.totalMetodosCreados);
    }
}