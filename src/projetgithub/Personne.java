/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author vivat
 */
package projetgithub;

public class Personne {
            private String nom;
            private int age;

            public Personne(String nom, int age){
                this.nom = nom;
                this.age= age;
            }
            public String getNom(){
                return nom;
            }
            
            public String presenter(){
                return nom + "," + age+ " ans";
            }
            
    
}
