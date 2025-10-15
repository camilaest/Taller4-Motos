package org.uniquindio.edu.co.poo.taller4.model;

public class ConColor extends MotoDecorador{
    public ConColor(IMoto moto) {
        super(moto);
    }

    public  void calcularkm() {
        moto.calcularkm() ;
        System.out.println("Moto con color y km");
    }
}
