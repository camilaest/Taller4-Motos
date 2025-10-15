package org.uniquindio.edu.co.poo.taller4.model;

public abstract  class MotoDecorador implements IMoto {

    public IMoto moto;

    public MotoDecorador(IMoto moto) {
        this.moto = moto;
    }



    public void calcularkm() {
        moto.calcularkm() ;
    }




}
