package tests;

import animals.AnimalType;
import animals.petstore.pet.types.Cat;
import animals.petstore.pet.types.Dog;
import animals.petstore.pet.types.Snake;
import animals.petstore.pet.attributes.Breed;
import animals.petstore.pet.attributes.Gender;
import animals.petstore.pet.attributes.Skin;
import animals.petstore.store.DuplicatePetStoreRecordException;
import animals.petstore.store.PetNotFoundSaleException;
import animals.petstore.store.PetStore;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.DynamicContainer.dynamicContainer;
import static org.junit.jupiter.api.DynamicTest.dynamicTest;

public class PetStoreTest
{
    private static PetStore petStore;

    @BeforeEach
    public void loadThePetStoreInventory() { petStore = new PetStore(); petStore.init(); }

    @Test
    @DisplayName("Inventory Count Test")
    public void validateInventory() { assertEquals(6, petStore.getPetsForSale().size(),"Inventory counts are off!"); }

    @Test
    @DisplayName("Print Inventory Test")
    public void printInventoryTest() { petStore.printInventory(); }

    @Test
    @DisplayName("Sale of Poodle Remove Item Test")
    public void poodleSoldTest() throws DuplicatePetStoreRecordException, PetNotFoundSaleException {
        int inventorySize = petStore.getPetsForSale().size() - 1;
        Dog poodle = new Dog(AnimalType.DOMESTIC, Skin.FUR, Gender.MALE, Breed.POODLE,
                new BigDecimal("650.00"), 1);

        petStore.soldPetItem(poodle);
        assertEquals(inventorySize, petStore.getPetsForSale().size(), "Expected inventory does not match actual");
    }

    @Test
    @DisplayName("Add and Sell Snake Test")
    public void addAndSellSnakeTest() throws DuplicatePetStoreRecordException, PetNotFoundSaleException {
        Snake snake = new Snake(AnimalType.DOMESTIC, "SCALES", Gender.FEMALE,
                new BigDecimal("200.00"), 999);

        petStore.addPetInventoryItem(snake);
        assertTrue(petStore.getPetsForSale().contains(snake));

        Snake soldSnake = (Snake) petStore.soldPetItem(snake);
        assertEquals(snake, soldSnake);
        assertFalse(petStore.getPetsForSale().contains(snake));
    }

    @ParameterizedTest
    @ValueSource(ints = {2, 4, 6, -10, 128, Integer.MIN_VALUE})
    void isNumberEven(int number) { assertTrue(number % 2 == 0); }
}
