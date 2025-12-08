package tests;

import animals.AnimalType;
import animals.petstore.pet.Pet;
import animals.petstore.pet.attributes.PetType;
import animals.petstore.pet.types.Snake;
import animals.petstore.store.DuplicatePetStoreRecordException;
import animals.petstore.store.PetNotFoundSaleException;
import animals.petstore.store.PetStore;
import org.junit.jupiter.api.*;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class SnakeTest {

    private static Snake snake;

    @BeforeAll
    static void initSnake() {
        snake = new Snake(AnimalType.DOMESTIC, "SCALES", null, new BigDecimal("200.00"), 1);
    }

    @Test
    @Order(1)
    @DisplayName("Snake Constructor and Getters Test")
    void testSnakeConstructorAndGetters() {
        assertEquals(AnimalType.DOMESTIC, snake.getAnimalType());
        assertEquals("SCALES", snake.getSkinType());
        assertEquals(1, snake.getPetStoreId());
        assertEquals(PetType.SNAKE, snake.getPetType());
        assertEquals(new BigDecimal("200.00"), snake.getCost());
    }

    @Test
    @Order(2)
    @DisplayName("Snake toString Contains Skin Type")
    void testSnakeToString() {
        String toStringResult = snake.toString();
        assertTrue(toStringResult.contains("The Snake skin type is SCALES"));
    }

    @Test
    @Order(3)
    @DisplayName("Add Snake to PetStore Inventory Test")
    void testAddSnakeToPetStore() {
        PetStore store = new PetStore();
        store.init();
        store.addPetInventoryItem(snake);

        assertTrue(store.getPetsForSale().contains(snake));
    }

    @Test
    @Order(4)
    @DisplayName("Sell Snake from PetStore Test")
    void testSellSnakeFromPetStore() throws DuplicatePetStoreRecordException, PetNotFoundSaleException {
        PetStore store = new PetStore();
        store.init();
        store.addPetInventoryItem(snake);

        Pet soldSnake = store.soldPetItem(snake);
        assertEquals(snake, soldSnake);
        assertFalse(store.getPetsForSale().contains(snake));
    }

    @Test
    @Order(5)
    @DisplayName("Sell Snake Not in Store Throws Exception")
    void testSellSnakeNotInStoreThrowsException() {
        PetStore store = new PetStore();
        store.init();

        Snake unsoldSnake = new Snake(AnimalType.DOMESTIC, "SCALES", null, new BigDecimal("200.00"), 999);

        assertThrows(PetNotFoundSaleException.class, () -> store.soldPetItem(unsoldSnake));
    }

    @Test
    @Order(6)
    @DisplayName("Duplicate Snake Throws Exception")
    void testDuplicateSnakeThrowsException() {
        PetStore store = new PetStore();
        store.init();
        store.addPetInventoryItem(snake);

        // Add duplicate
        Snake duplicateSnake = new Snake(AnimalType.DOMESTIC, "SCALES", null, new BigDecimal("200.00"), snake.getPetStoreId());
        store.addPetInventoryItem(duplicateSnake);

        assertThrows(DuplicatePetStoreRecordException.class, () -> store.soldPetItem(snake));
    }
}
