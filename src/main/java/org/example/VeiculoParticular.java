package org.example;

public class VeiculoParticular extends Veiculo {

    @Override
    public float calcularIPVA() {
        return this.getValorVenal() * 0.03f;
    }
}
