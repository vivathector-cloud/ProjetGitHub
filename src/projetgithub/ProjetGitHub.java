/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package projetgithub;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author vivat
 */
public class ProjetGitHub {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        List<Personne> carnet = new ArrayList<>();
        carnet.add(new Personne("Hector", 19));
        carnet.add(new Personne("Jules", 20));
        carnet.add(new Personne("TOTO", 16));

        for (Personne p : carnet) {
            System.out.println(p.presenter());
        }

        String recherche = "Jules";
        boolean trouve = false;

        for (Personne p : carnet) {
            if (p.getNom().equalsIgnoreCase(recherche)) {
                System.out.println("Trouve : " + p.presenter());
                trouve = true;
            }
        }
        if (!trouve) {
            System.out.println(recherche + " n'est pas dans le carnet");
        }
    }

}
