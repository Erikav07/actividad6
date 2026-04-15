package Control;

import java.util.Objects;
import java.util.Comparator;

public class PeriodoCosecha implements Comparable<PeriodoCosecha> {
    private float cantidadEstimadaPorHectarea;
    private String temporada;
    private Fruta fruta;

    public PeriodoCosecha(String temporada,
                          float cantidadEstimadaPorHectarea,
                          Fruta fruta) {

        this.temporada = temporada;
        this.cantidadEstimadaPorHectarea = cantidadEstimadaPorHectarea;
        this.fruta = fruta;
    }

    public float calcularProduccionTotal() {
        return fruta.getExtension() * cantidadEstimadaPorHectarea;
    }

    public float obtenerCostoTotalPeriodo() {
        return calcularProduccionTotal() *
                fruta.getCostoProduccion();
    }

    public float obtenerGananciasEstimadas() {
        float ingreso = calcularProduccionTotal() *
                fruta.getPrecioVenta();
        return ingreso - obtenerCostoTotalPeriodo();
    }

    public String getTemporada() {
        return temporada;
    }

    public float getCantidadEstimadaPorHectarea() {
        return cantidadEstimadaPorHectarea;
    }

    public Fruta getFruta() {
        return fruta;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PeriodoCosecha that = (PeriodoCosecha) o;
        return Float.compare(that.cantidadEstimadaPorHectarea, cantidadEstimadaPorHectarea) == 0
                && Objects.equals(temporada, that.temporada)
                && Objects.equals(fruta, that.fruta);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cantidadEstimadaPorHectarea, temporada, fruta);
    }

    @Override
    public int compareTo(PeriodoCosecha otro) {
        return Float.compare(this.calcularProduccionTotal(), otro.calcularProduccionTotal());
    }

    public static Comparator<PeriodoCosecha> compararPorGanancia =
            (a, b) -> Float.compare(a.obtenerGananciasEstimadas(), b.obtenerGananciasEstimadas());

    @Override
    public String toString() {
        return "Temporada: " + temporada +
                "\nProducción total: " + calcularProduccionTotal() +
                "\nCosto total: " + obtenerCostoTotalPeriodo() +
                "\nGanancia estimada: " + obtenerGananciasEstimadas();
    }
}