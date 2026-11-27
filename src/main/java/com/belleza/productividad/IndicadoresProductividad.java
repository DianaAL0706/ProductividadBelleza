
package com.belleza.productividad;

public class IndicadoresProductividad {

    // Calcula el porcentaje de cumplimiento de producción
    public double calcularCumplimiento(double unidadesProgramadas,
                                      double unidadesProducidas) {

        if (!Double.isFinite(unidadesProgramadas)
                || !Double.isFinite(unidadesProducidas)
                || unidadesProgramadas <= 0
                || unidadesProducidas < 0) {
            throw new IllegalArgumentException(
                    "Los datos de producción no son válidos.");
        }

        return (unidadesProducidas / unidadesProgramadas) * 100;
    }

    // Calcula las unidades producidas por hora
    public double calcularUnidadesPorHora(double unidadesProducidas,
                                         double horasOperacion) {

        if (!Double.isFinite(unidadesProducidas)
                || !Double.isFinite(horasOperacion)
                || horasOperacion <= 0
                || unidadesProducidas < 0) {
            throw new IllegalArgumentException(
                    "Los datos de operación no son válidos.");
        }

        return unidadesProducidas / horasOperacion;
    }
}