/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.lstic.bibliotheque;

/**
 *
 * @author T480
 */

public class Livre extends Document {

    private String auteur;
    private int nbPages;

   
    public Livre(String code, String titre, String auteur, int nbPages) {
        super(code, titre);
        this.auteur   = auteur;
        this.nbPages  = nbPages;
    }

  
    public void emprunter() {
        if (isDisponible()) {
            setDisponible(false);
            System.out.println("Livre emprunté : " + getTitre());
        } else {
            System.out.println("Impossible : \"" + getTitre() + "\" est déjà emprunté.");
        }
    }

    
    public void rendre() {
        setDisponible(true);
        System.out.println("Livre rendu : " + getTitre());
    }

    
    @Override
    public void afficherInfos() {
        super.afficherInfos();  
        System.out.println("Auteur  : " + auteur);
        System.out.println("Pages   : " + nbPages);
        System.out.println("----------------------");
    }
}