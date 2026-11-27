
package com.belleza.productividad;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class IndicadoresProductividadTest {

    private final IndicadoresProductividad indicadores =
            new IndicadoresProductividad();

    @Test
    public void testCalcularCumplimiento() {
        double resultado = indicadores.calcularCumplimiento(1000, 900);
        assertEquals(90.0, resultado, 0.001);
    }

    @Test
    public void testCalcularUnidadesPorHora() {
        double resultado = indicadores.calcularUnidadesPorHora(900, 6);
        assertEquals(150.0, resultado, 0.001);
    }

    @Test
    public void testProduccionProgramadaCero() {
        assertThrows(IllegalArgumentException.class, () ->
                indicadores.calcularCumplimiento(0, 900));
    }

    @Test
    public void testHorasOperacionCero() {
        assertThrows(IllegalArgumentException.class, () ->
                indicadores.calcularUnidadesPorHora(900, 0));
    }

    @Test
    public void testProduccionNegativa() {
        assertThrows(IllegalArgumentException.class, () ->
                indicadores.calcularCumplimiento(1000, -100));
    }

    @Test
    public void testProduccionSuperiorProgramada() {
        double resultado = indicadores.calcularCumplimiento(1000, 1200);
        assertEquals(120.0, resultado, 0.001);
    }
}
