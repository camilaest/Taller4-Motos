package org.uniquindio.edu.co.poo.taller4.model;

import java.util.ArrayList;

public class DataBase {

    private  ArrayList<Moto> listaMotos = new ArrayList<>();
    private static DataBase db;

    private DataBase (){}

    public static DataBase getInstance(){
        if(db == null){
            db = new DataBase();
        }
        return db;
    }

    public void agregarMoto(Moto moto){
        listaMotos.add(moto);
    }


}
