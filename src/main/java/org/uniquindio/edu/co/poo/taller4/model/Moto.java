package org.uniquindio.edu.co.poo.taller4.model;

public abstract class Moto {

    protected String placa;
    protected String marca;
    protected String modelo;
    protected String tipo;

    public Moto(String placa, String marca, String modelo, String tipo) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.tipo = tipo;
    }

    public String getPlaca() { return placa; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public String getTipo() { return tipo; }

    public abstract void encender();

    @Override
    public String toString() {
        return "Moto{" +
                "placa='" + placa + '\'' +
                ", marca='" + marca + '\'' +
                ", modelo='" + modelo + '\'' +
                ", tipo='" + tipo + '\'' +
                '}';
    }
}
