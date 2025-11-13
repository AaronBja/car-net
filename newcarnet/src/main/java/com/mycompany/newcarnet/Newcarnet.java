/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Project/Maven2/JavaApp/src/main/java/${packagePath}/${mainClassName}.java to edit this template
 */

package com.mycompany.newcarnet;

import java.time.LocalDate;

/**
 *
 * @author benjabria
 */
public class Newcarnet {

    public static void main(String[] args) {
        EntretienType type1 = new EntretienType(1, 10000, 1000);
        EntretienType type2 = new EntretienType(2, 20000, 1000);
        
        
        Vehicule vehicule1 = new Vehicule("AB 1", 10000);
        Vehicule vehicule2 = new Vehicule("DC 2", 10000);
        
        
        Entretien entretien1 = new Entretien(LocalDate.of(2025,10,10), "toto", type1, vehicule1, 11000);
        Entretien entretien2 = new Entretien(LocalDate.of(2020,1,15), "tata", type2, vehicule2, 12000);
        
               
        vehicule1.ajouteEntretien(entretien1);
        vehicule1.ajouteEntretien(entretien1);
        vehicule1.ajouteEntretien(entretien2);
//        System.out.println("nb entretien v1 " + vehicule1.getNbEntretiens());
//        System.out.println("entetien n°2 " + vehicule1.getUnEntretien(1).toString());
//        System.out.println("mes entr v1 " + vehicule1.getmesEntretiens());

//        System.out.println("mes entr v1 " + vehicule1.getmesEntretiens().get(1));
        Atelier atelier1 = new Atelier();
        atelier1.addVehicule(vehicule1);
        atelier1.addVehicule(vehicule2);

        
          atelier1.affVehiculesAEntretenir();
        
    }
        
}

