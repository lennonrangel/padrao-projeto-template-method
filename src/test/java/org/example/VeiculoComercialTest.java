package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VeiculoComercialTest {

    @Test
    void deveCalcularIPVAVeiculoComercial() {
        VeiculoComercial veiculo = new VeiculoComercial();
        veiculo.setValorVenal(80000f);
        assertEquals(1200.0f, veiculo.calcularIPVA(), 0.01f);
    }

    @Test
    void deveRetornarInfoVeiculoComercial() {
        VeiculoComercial veiculo = new VeiculoComercial();
        veiculo.setPlaca("XYZ9Z99");
        veiculo.setModelo("Sprinter");
        veiculo.setValorVenal(80000f);
        assertEquals("VeiculoComercial{placa='XYZ9Z99', modelo='Sprinter', ipva=R$1200.0}", veiculo.getInfo());
    }
}
