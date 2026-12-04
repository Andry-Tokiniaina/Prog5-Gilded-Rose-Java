
package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ConjuredItemTest {

    private void assertItemAfterUpdate(
            String itemName,
            int initialSellIn,
            int initialQuality,
            int expectedSellIn,
            int expectedQuality
    ) {
        Item item = new Item(itemName, initialSellIn, initialQuality);

        GildedRose gildedRose = new GildedRose(new Item[]{item});
        gildedRose.updateQuality();

        assertEquals(expectedSellIn, item.sellIn);
        assertEquals(expectedQuality, item.quality);
    }

    // Conjured items

    @Test
    void conjuredManaCakeDegradesTwiceAsFast() {
        assertItemAfterUpdate("Conjured Mana Cake", 5, 10, 4, 8);
    }

    @Test
    void conjuredElixirDegradesTwiceAsFast() {
        assertItemAfterUpdate("Conjured Elixir", 5, 10, 4, 8);
    }

    @Test
    void conjuredSwordDegradesTwiceAsFast() {
        assertItemAfterUpdate("Conjured Sword", 5, 10, 4, 8);
    }

    @Test
    void conjuredItemDegradesFourPointsAfterExpiration() {
        assertItemAfterUpdate("Conjured Mana Cake", -1, 10, -2, 6);
    }

    @Test
    void conjuredItemDegradesFourPointsOnExpirationDay() {
        assertItemAfterUpdate("Conjured Elixir", 0, 10, -1, 6);
    }

    @Test
    void conjuredItemQualityCannotBecomeNegative() {
        assertItemAfterUpdate("Conjured Sword", 5, 1, 4, 0);
    }

    @Test
    void conjuredItemWithZeroQualityStaysAtZero() {
        assertItemAfterUpdate("Conjured Mana Cake", 5, 0, 4, 0);
    }

    // Non-conjured items

    @Test
    void normalItemDoesNotUseConjuredDegradation() {
        assertItemAfterUpdate("Mana Cake", 5, 10, 4, 9);
    }

    @Test
    void normalItemWithSimilarNameDoesNotUseConjuredDegradation() {
        assertItemAfterUpdate("Super Conjured Sword", 5, 10, 4, 9);
    }

    @Test
    void normalItemDegradesTwiceAfterExpiration() {
        assertItemAfterUpdate("Iron Sword", -1, 10, -2, 8);
    }
}
