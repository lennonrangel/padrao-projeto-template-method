package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VeiculoParticularTest {

    @Test
    void deveCalcularIPVAVeiculoParticular() {
        VeiculoParticular veiculo = new VeiculoParticular();
        veiculo.setValorVenal(50000f);
        assertEquals(1500.0f, veiculo.calcularIPVA(), 0.01f);
    }

    @Test
    void deveRetornarInfoVeiculoParticular() {
        VeiculoParticular veiculo = new VeiculoParticular();
        veiculo.setPlaca("ABC1D23");
        veiculo.setModelo("Civic");
        veiculo.setValorVenal(50000f);
        assertEquals("Veiculo{placa='ABC1D23', modelo='Civic', ipva=R$1500.0}", veiculo.getInfo());
    }
}
