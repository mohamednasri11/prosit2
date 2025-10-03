public class ZooManagement {
    public static void main(String[] args) {

        Animal lion = new Animal("Felidae", "Simba", 5, true);
        Animal elephant = new Animal("Elephantidae", "Dumbo", 10, true);
        Animal crocodile = new Animal("Crocodylidae", "Kroko", 7, false);


        Zoo myZoo = new Zoo("Parc Animalier ESPRIT", "Tunis", 20);


        myZoo.addAnimal(lion);
        myZoo.addAnimal(elephant);
        myZoo.addAnimal(crocodile);


        myZoo.displayZoo();


        System.out.println("\nAffichage via toString():");
        System.out.println(myZoo);


        System.out.println("\nAnimaux (détails) :");
        for (Animal a : myZoo.getAnimals()) {
            System.out.println(a);
        }
    }
}