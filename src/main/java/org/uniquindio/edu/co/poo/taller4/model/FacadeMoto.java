package org.uniquindio.edu.co.poo.taller4.model;

public class FacadeMoto {

    public Moto moto;

    public EnviarAlerta alerta;

    public CalcularRecorrido encender;

    public FacadeMoto(EnviarAlerta alerta, CalcularRecorrido encender) {
        this.alerta = alerta;
        this.encender = encender;
    }

    public void encenderMoto() {
        moto.calcularRecorrido();
        moto.enviarAlerta();
    }

}
