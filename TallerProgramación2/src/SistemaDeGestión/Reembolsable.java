package SistemaDeGestión;

public interface Reembolsable {

    public boolean reembolsar(double cantidad);

    public default void mostrarPoliticaReembolso() {
        System.out.println("Política estándar: devoluciones permitidas dentro de 30 días calendario.");
    }
}