package FactoryPattern.src.factoryPattern;

public class PetFactory {
    public Pet createPet(int choice) {
        switch (choice) {
            case 1:
                return new Dog();
            case 2:
                return new Cat();
            default:
                return null;
        }
    }
}



