//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class ZooManagement {

        public static void main(String[] args) {
            // Création d'animaux avec le constructeur
            Animal lion = new Animal("Félins", "Lion", 5, true);
            Animal perroquet = new Animal("Oiseaux", "Perroquet", 2, false);

            // Création du zoo avec le constructeur
            Zoo myZoo = new Zoo("My Zoo", "Tunis", 20);

            // Ajout des animaux au zoo
            myZoo.addAnimal(lion);
            myZoo.addAnimal(perroquet);

            // Affichage des infos du zoo
            myZoo.displayZoo();

            // Affichage avec toString()
            System.out.println(myZoo);

            // Affichage d'un animal
            System.out.println(lion);
            System.out.println(perroquet);
        }
    }