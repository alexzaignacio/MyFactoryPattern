package FactoryPattern.src.factoryPattern;

import java.util.Scanner;

public class Clinic {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        PetFactory factory = new PetFactory();

        while (true) {
            System.out.println("[1] Dog");
            System.out.println("[2] Cat");
            System.out.println("[3] Exit");
            System.out.print("\nChoose your pet number: ");
            Integer choice = input.nextInt();

            if (choice == 3) {
                System.out.println("Exiting the pet clinic. Goodbye!");
                break;
            }

            Pet pet = factory.createPet(choice);

            if (pet == null) {
                System.out.println("Invalid choice! Please pick 1, 2, or 3.");
                continue;
            }

            PetRecord petFile = new PetRecord();


            if (choice == 1) {
                petFile.setPetId("D01");
                petFile.setPetName("Bantay");
                ((Dog) pet).setBreed("German Shepherd");
            } else if (choice == 2) {
                petFile.setPetId("C01");
                petFile.setPetName("Muning");
                ((Cat) pet).setNoOfLives(9);
            }

            petFile.setPet(pet);

            System.out.println("Pet id is " + petFile.getPetId());
            System.out.println("Pet name is " + petFile.getPetName());
            System.out.println("Pet kind: " + petFile.getPet().getClass().getSimpleName());
            System.out.println("Communication sound: " + petFile.getPet().makeSound());
            System.out.println("Play mode: " + petFile.getPet().play());

            if (pet instanceof Dog) {
                System.out.println("Breed: " + ((Dog) pet).getBreed());
            } else if (pet instanceof Cat) {
                System.out.println("Number of lives: " + ((Cat) pet).getNoOfLives());
            }

            System.out.println();
        }

        input.close();
    }
}