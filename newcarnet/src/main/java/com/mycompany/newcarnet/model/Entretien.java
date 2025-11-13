/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.newcarnet.model;
import java.time.*;
import java.util.*;
/**
 *
 * @author benjabria
 */
public class Entretien {
    private LocalDate date;
    private String commentaire;
    private EntretienType type;
    private Vehicule vehicule;
    private int nbKmCompteur;
    
    public Entretien(LocalDate date, String commentaire, EntretienType type, Vehicule vehicule, int km) {
         this.date = date;
         this.commentaire = commentaire;
         this.type = type;
         this.vehicule = vehicule;
         this.nbKmCompteur=km;
    }
    public int getnbKmCompteur(){
        return vehicule.getNbKmActuel();
    }

    @Override
    public String toString() {
        return "Entretien{" + "date=" + date + ", commentaire=" + commentaire + ", type=" + type + '}';
    }
   
}
