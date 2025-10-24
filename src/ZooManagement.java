package tn.esprit.gestionzoo.main;

import tn.esprit.gestionzoo.entities.Animal;
import tn.esprit.gestionzoo.entities.Zoo;

public class ZooManagement {
    public static void main(String[] args) {
        Zoo zoo = new Zoo("SafariLand", 2);

        Animal a1 = new Animal("Simba", "Lion", 5);
        Animal a2 = new Animal("Nemo", "Poisson", 2);
        Animal a3 = new Animal("Toto", "Singe", -1); // test âge négatif

        zoo.ajouterAnimal(a1);
        zoo.ajouterAnimal(a2);
        zoo.ajouterAnimal(a3); // zoo plein → refusé

        zoo.afficherAnimaux();

        // Recherche
        Animal trouve = zoo.chercherAnimal("Simba");
        System.out.println(trouve != null ? "✅ Trouvé : " + trouve : "❌ Non trouvé");
    }
}
