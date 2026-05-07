package org.example;

public class VeiculoComercial extends Veiculo {

    @Override
    public float calcularIPVA() {
        return this.getValorVenal() * 0.015f;
    }

    @Override
    public String getTipo() {
        return "VeiculoComercial";
    }
}
