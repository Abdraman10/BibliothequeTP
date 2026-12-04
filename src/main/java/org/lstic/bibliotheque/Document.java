/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.lstic.bibliotheque;

/**
 *
 * @author T480
 */

public class Document {
   
    private String code;
    private String titre;
    private boolean disponible = true; // initialisé à true par défaut

   
    public Document(String code, String titre) {
        this.code = code;
        this.titre = titre;
    }

   
    public String getCode()    { return code; }
    public String getTitre()   { return titre; }
    public boolean isDisponible() { return disponible; }

    public void setCode(String code) {
        if (code != null && !code.trim().isEmpty()) {
            this.code = code;
        } else {
            System.out.println("Erreur : le code ne peut pas être vide.");
        }
    }

    public void setTitre(String titre) {
        if (titre != null && !titre.trim().isEmpty()) {
            this.titre = titre;
        } else {
            System.out.println("Erreur : le titre ne peut pas être vide.");
        }
    }

    
    protected void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

   
    public void afficherInfos() {
        System.out.println("Code    : " + code);
        System.out.println("Titre   : " + titre);
        System.out.println("Etat    : " + (disponible ? "Disponible" : "Emprunté"));
    }
}