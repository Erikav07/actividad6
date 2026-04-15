package Control;

import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {

        Fruta manzana = new Fruta("Manzana", 10.5f, 2.0f, 5.0f);

        PeriodoCosecha primavera = new PeriodoCosecha("Primavera", 100f, manzana);
        PeriodoCosecha verano = new PeriodoCosecha("Verano", 120f, manzana);
        PeriodoCosecha otono = new PeriodoCosecha("Otoño", 90f, manzana);

        manzana.agregarPeriodo(primavera);
        manzana.agregarPeriodo(verano);
        manzana.agregarPeriodo(otono);

        ArrayList<PeriodoCosecha> lista = manzana.obtenerPeriodos();

        System.out.println("=== ORDEN NATURAL ===");
        Collections.sort(lista);
        for (PeriodoCosecha p : lista) {
            System.out.println(p);
            System.out.println("-----");
        }

        System.out.println("=== ORDEN POR GANANCIA ===");
        Collections.sort(lista, PeriodoCosecha.compararPorGanancia);
        for (PeriodoCosecha p : lista) {
            System.out.println(p);
            System.out.println("-----");
        }

        PeriodoCosecha otra = new PeriodoCosecha("Primavera", 100f, manzana);
        System.out.println("Equals: " + primavera.equals(otra));
    }
}