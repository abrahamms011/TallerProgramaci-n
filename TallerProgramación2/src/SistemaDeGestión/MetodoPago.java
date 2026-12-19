package SistemaDeGestión;

import java.util.UUID;

public abstract class MetodoPago {

    protected String titular;
    protected double saldoDisponible;
    protected final String idAuditoria;

    public static int totalMetodosCreados;

    static {
        totalMetodosCreados = 0;
        System.out.println("[AUDITORÍA SISTEMA] Módulo de Métodos de Pago inicializado formalmente.");
    }

    {
        idAuditoria = "AUD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
        totalMetodosCreados++;
        System.out.println("[REGISTRO] Método #" + totalMetodosCreados + " generado | Código: " + idAuditoria);
    }

    public MetodoPago(String nombreTitular, double saldoInicial) {
        this.titular = nombreTitular;
        this.saldoDisponible = saldoInicial;
    }

    public abstract boolean procesarPago(double monto);

    public boolean procesarPago(double monto, String divisa) {

        if (monto <= 0 || divisa == null) {
            System.out.println("Error: el valor o la divisa no son válidos.");
            return false;
        }

        double factorCambio = 1.0;

        switch (divisa.toUpperCase()) {
            case "EUR":
                factorCambio = 1.10;
                break;

            case "MXN":
                factorCambio = 0.055;
                break;
        }

        double totalEnUSD = monto * factorCambio;

        System.out.println("\n--- DETALLE DE CONVERSIÓN ---");
        System.out.println("Divisa ingresada: " + divisa);
        System.out.println("Valor original: " + monto);
        System.out.println("Tasa de cambio: " + factorCambio);
        System.out.println("Equivalente en USD: " + totalEnUSD);

        return procesarPago(totalEnUSD);
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldoDisponible() {
        return saldoDisponible;
    }
}