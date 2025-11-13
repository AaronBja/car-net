/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.newcarnet.model;
import java.util.*;
import java.time.*;
/**
 *
 * @author Laumonier
 */
public class Vehicule {
    
    private String numImma;
    private int nbKmActuel;
    private ArrayList<Entretien> mesEntretiens = new ArrayList<Entretien>();

    public Vehicule(String numImma, int nbKmActuel) {
        this.numImma = numImma;
        this.nbKmActuel = nbKmActuel;
    }

    public int getNbKmActuel() {
        return nbKmActuel;
    }

    public ArrayList<Entretien> getmesEntretiens(){
        return this.mesEntretiens;
    }
    /**
    * index: de 0 à (size-1) !!!    
    */
    public Entretien getUnEntretien(int index) {
        if (index >= 0 && index < mesEntretiens.size()) {
            return mesEntretiens.get(index);
        }
        return null;
    }

    
    public int getNbEntretiens(){
        return mesEntretiens.size();
    }
    
    public void ajoutEntretien(Entretien entreien){
        mesEntretiens.add(entreien);
    }

    @Override
    public String toString() {
        return "Vehicule{" + "numImma=" + numImma + ", nbKmActuel=" + nbKmActuel + '}';
    }
    
    
}
