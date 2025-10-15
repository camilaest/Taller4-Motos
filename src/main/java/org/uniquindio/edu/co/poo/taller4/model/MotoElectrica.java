package org.uniquindio.edu.co.poo.taller4.model;

public class MotoElectrica extends Moto{

    private String carga;

    private MotoElectrica(Builder builder) {
        super(builder.placa, builder.marca, builder.modelo, "Eléctrica");
        this.carga = builder.carga;
    }

    public static class Builder {
        private String placa;
        private String marca;
        private String modelo;
        private String carga;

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

        public Builder setCarga(String carga) {
            this.carga = carga;
            return this;
        }

        public MotoElectrica build() {
            return new MotoElectrica(this);
        }
    }

    @Override
    public void encender() {
        System.out.println("🔋 Encendiendo moto eléctrica con carga: " + carga);
    }


}
