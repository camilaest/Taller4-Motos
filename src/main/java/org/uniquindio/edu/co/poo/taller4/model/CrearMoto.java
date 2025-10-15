package org.uniquindio.edu.co.poo.taller4.model;

public class CrearMoto {

    public static Moto crearMoto(String tipo, String placa, String marca, String modelo) {
        if (tipo.equalsIgnoreCase("electrica")) {
            return new MotoElectrica.Builder()
                    .setPlaca(placa)
                    .setMarca(marca)
                    .setModelo(modelo)
                    .setCarga("80%")
                    .build();
        } else if (tipo.equalsIgnoreCase("convencional")) {
            return new MotoConvencional.Builder()
                    .setPlaca(placa)
                    .setMarca(marca)
                    .setModelo(modelo)
                    .setCombustible("Gasolina Extra")
                    .build();
        } else {
            throw new IllegalArgumentException("Tipo de moto no válido");
        }
    }
}

