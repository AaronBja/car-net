/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.newcarnet.model;

/**
 *
 * @author karaly
 */
public class EntretienType {
    private int code;
    private int nbKm;
    private int nbKmTolere;

    public EntretienType(int code, int nbKm, int nbKmTolere){
        this.code= code;
        this.nbKm= nbKm;
        this.nbKmTolere= nbKmTolere;
    }

    public int getNbKm(){
        return nbKm;
    }
    
    public int getNbKmTolere(){
        return nbKmTolere;
    }
 
    public String toString(){
        return"Code"+code+",Intervalle :"+nbKm+"km, Tolérance: + -"+nbKmTolere+"km";
    }
}
