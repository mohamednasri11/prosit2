
public class Main {
    public static void main(String[] args) {
        Zoo zoo = new Zoo("SafariLand", 3);

        // Ajout d'animaux
        zoo.ajouterAnimal(new Animal("Simba", "Lion"));
        zoo.ajouterAnimal(new Animal("Nemo", "Poisson"));
        zoo.ajouterAnimal(new Animal("Bella", "Girafe"));

        // Tentative d’ajouter un animal de plus que la capacité
        zoo.ajouterAnimal(new Animal("Toto", "Singe"));

        // Affichage des animaux
        zoo.afficherAnimaux();

        // Recherche d’un animal
        Animal trouve = zoo.chercherAnimal("Nemo");
        if (trouve != null) {
            System.out.println(" Animal trouvé : " + trouve);
        } else {
            System.out.println(" Animal non trouvé !");
        }

        // Recherche d’un animal inexistant
        Animal introuvable = zoo.chercherAnimal("Rex");
        if (introuvable == null) {
            System.out.println(" Rex n'est pas dans le zoo.");
        }
    }
}
