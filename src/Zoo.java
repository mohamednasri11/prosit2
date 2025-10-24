package tn.esprit.gestionzoo.entities;

public class Zoo {
    private String nom;
    private Animal[] animals;
    private int nbAnimals;

    public Zoo(String nom, int capacite) {
        setNom(nom); // on passe par le setter pour la validation
        this.animals = new Animal[capacite];
        this.nbAnimals = 0;
    }

    // === Sécurisation du nom ===
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        if (nom != null && !nom.trim().isEmpty()) {
            this.nom = nom;
        } else {
            System.out.println("️ Erreur : le nom du zoo ne peut pas être vide. Nom par défaut : 'Zoo Inconnu'");
            this.nom = "Zoo Inconnu";
        }
    }

    public int getNbAnimals() {
        return nbAnimals;
    }

    public Animal[] getAnimals() {
        return animals;
    }

    // Nouvelle méthode demandée : isZooFull()
    public boolean isZooFull() {
        return nbAnimals >= animals.length;
    }

    // Méthode modifiée : ajouterAnimal()
    public boolean ajouterAnimal(Animal a) {
        if (isZooFull()) {
            System.out.println(" Le zoo est plein, impossible d'ajouter : " + a.getNom());
            return false;
        }
        animals[nbAnimals++] = a;
        return true;
    }

    //  Afficher tous les animaux
    public void afficherAnimaux() {
        if (nbAnimals == 0) {
            System.out.println("Le zoo ne contient aucun animal.");
        } else {
            System.out.println("Animaux dans le zoo " + nom + " :");
            for (int i = 0; i < nbAnimals; i++) {
                System.out.println("- " + animals[i]);
            }
        }
    }

    //  Recherche d’un animal par nom
    public Animal chercherAnimal(String nom) {
        for (int i = 0; i < nbAnimals; i++) {
            if (animals[i].getNom().equalsIgnoreCase(nom)) {
                return animals[i];
            }
        }
        return null;
    }
}

