/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.lstic.bibliotheque;

/**
 *
 * @author T480
 */

public class Main {
    public static void main(String[] args) {

       
        Livre l1 = new Livre("L001", "Le Petit Prince", "Saint-Exupéry", 96);
        Livre l2 = new Livre("L002", "1984", "George Orwell", 328);
        Revue r1 = new Revue("R001", "Science & Vie", 1250, 2024);

        
        System.out.println("=== ETAT INITIAL ===");
        l1.afficherInfos();
        l2.afficherInfos();
        r1.afficherInfos();

        
        System.out.println("=== EMPRUNT LIVRE 1 (1ère fois) ===");
        l1.emprunter();
        l1.afficherInfos();

       
        System.out.println("=== EMPRUNT LIVRE 1 (2ème fois) ===");
        l1.emprunter();

      
        System.out.println("=== RETOUR LIVRE 1 ===");
        l1.rendre();
        l1.afficherInfos();

        
        System.out.println("=== EMPRUNT REVUE ===");
        r1.emprunter();
        r1.afficherInfos();
    }
}