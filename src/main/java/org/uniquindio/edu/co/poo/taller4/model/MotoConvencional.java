package org.uniquindio.edu.co.poo.taller4.model;

public class MotoConvencional extends Moto{

    private String combustible;

    private MotoConvencional(Builder builder) {
        super(builder.placa, builder.marca, builder.modelo, "Convencional");
        this.combustible = builder.combustible;
    }

    public static class Builder {
        private String placa;
        private String marca;
        private String modelo;
        private String combustible;

        public Builder setPlaca(String placa) {
            this.placa = placa;
            return this;
        }

        public Builder setMarca(String marca) {
            this.marca = marca;
            return this;
        }

        public Builder setModelo(String modelo) {
            this.modelo = modelo;
            return this;
        }

        public Builder setCombustible(String combustible) {
            this.combustible = combustible;
            return this;
        }

        public MotoConvencional build() {
            return new MotoConvencional(this);
        }
    }

    @Override
    public void encender() {
        System.out.println("⛽ Encendiendo moto convencional con combustible: " + combustible);
    }



}
