import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class InventoryItemTest {
    private InventoryItem item;

    @BeforeEach
    void setUp() {
        item = new InventoryItem("Carlos", 10, 2.5);
    }

    //Invariante: quantity nunca puede ser negativo
    @Test
    void quantityNeverNegativeInitially() {
        assertTrue(item.getQuantity() >= 0, "La cantidad no debe ser negativa");
    }

    //Invariante: price nunca puede ser negativo
    @Test
    void priceNeverNegativeInitially() {
        double inferirPrice = item.totalValue() / item.getQuantity();
        assertTrue(inferirPrice >= 0.0, "El precio no debe ser negativo");
    }

    //Prueba funcional: addStock() incrementa correctamente el inventario
    @Test
    void addStockIncreasesQuantity() {
        item.addStock(5);
        assertEquals(15, item.getQuantity());
    }

    //Prueba funcional: sell() descuenta correctamente cuando hay stock disponible
    @Test
    void sellDecreasesQuantityWhenStockAvailable() {
        item.sell(3);
        assertEquals(7, item.getQuantity());
    }

    //Prueba funcional: totalValue() retorna quantity * price correctamente
    @Test
    void totalValueReturnsQuantityTimesPrice() {
        assertEquals(10 * 2.5, item.totalValue(), 1e-9);
        item.addStock(2);
        assertEquals(12 * 2.5, item.totalValue(), 1e-9);
        item.sell(4);
        assertEquals(8 * 2.5, item.totalValue(), 1e-9);
    }

    //Excepción: Crear item con cantidad negativa
    @Test
    void creatingItemWithNegativeQuantityThrows() {
        assertThrows(IllegalArgumentException.class, () -> new InventoryItem("Maria", -1, 1.0));
    }

    //Excepción: Crear item con precio negativo
    @Test
    void creatingItemWithNegativePriceThrows() {
        assertThrows(IllegalArgumentException.class, () -> new InventoryItem("Maria", 1, -0.01));
    }

    //Excepción: addStock con cantidad ≤ 0
    @Test
    void addStockWithNonPositiveThrows() {
        assertThrows(IllegalArgumentException.class, () -> item.addStock(0));
        assertThrows(IllegalArgumentException.class, () -> item.addStock(-5));
    }

    //Excepción: sell con cantidad ≤ 0
    @Test
    void sellWithNonPositiveThrows() {
        assertThrows(IllegalArgumentException.class, () -> item.sell(0));
        assertThrows(IllegalArgumentException.class, () -> item.sell(-2));
    }

    //Excepción: sell con cantidad mayor que el stock disponible
    @Test
    void sellMoreThanAvailableThrows() {
        int moreThanStock = item.getQuantity() + 1;
        assertThrows(IllegalStateException.class, () -> item.sell(moreThanStock));
    }
}
