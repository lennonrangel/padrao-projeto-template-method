package org.example;

public abstract class Veiculo {

    private String placa;
    protected String modelo;
    private float valorVenal;

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public float getValorVenal() {
        return valorVenal;
    }

    public void setValorVenal(float valorVenal) {
        this.valorVenal = valorVenal;
    }

    public abstract float calcularIPVA();

    public String getTipo() {
        return "Veiculo";
    }

    public String getInfo() {
        return getTipo() + "{" +
                "placa='" + this.placa + '\'' +
                ", modelo='" + this.modelo + '\'' +
                ", ipva=R$" + this.calcularIPVA() +
                '}';
    }
}
