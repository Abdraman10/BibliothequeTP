/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.lstic.bibliotheque;

/**
 *
 * @author T480
 */

public class Revue extends Document {

    private int numero;
    private int annee;

    public Revue(String code, String titre, int numero, int annee) {
        super(code, titre);
        this.numero = numero;
        this.annee  = annee;
    }

    public void emprunter() {
        if (isDisponible()) {
            setDisponible(false);
            System.out.println("Revue empruntée : " + getTitre());
        } else {
            System.out.println("Impossible : \"" + getTitre() + "\" est déjà empruntée.");
        }
    }

    public void rendre() {
        setDisponible(true);
        System.out.println("Revue rendue : " + getTitre());
    }

    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("Numéro  : " + numero);
        System.out.println("Année   : " + annee);
        System.out.println("----------------------");
    }
}
