package animals.petstore.pet.types;

import animals.AnimalType;
import animals.petstore.pet.Pet;
import animals.petstore.pet.attributes.Gender;
import animals.petstore.pet.attributes.PetType;

import java.math.BigDecimal;

public class Snake extends Pet {

    private AnimalType animalType;
    private String skinType; // snakes have scales, so we can store this

    public Snake(AnimalType animalType, String skinType, Gender gender, BigDecimal cost, int petStoreId) {
        super(PetType.SNAKE, cost, gender, petStoreId);
        this.animalType = animalType;
        this.skinType = skinType;
    }

    public AnimalType getAnimalType() {
        return animalType;
    }

    public String getSkinType() {
        return skinType;
    }

    @Override
    public String toString() {
        return super.toString() +
                "The Snake skin type is " + this.skinType + "!\n";
    }
}
