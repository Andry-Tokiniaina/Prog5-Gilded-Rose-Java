
package com.gildedrose;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GildedRoseTest {

    // Helper : crée un article, exécute updateQuality et vérifie le résultat.
    private void assertItemAfterUpdate(
            String name,
            int initialSellIn,
            int initialQuality,
            int expectedSellIn,
            int expectedQuality
    ) {
        Item item = new Item(name, initialSellIn, initialQuality);
        GildedRose app = new GildedRose(new Item[]{item});

        app.updateQuality();

        assertEquals(expectedSellIn, item.sellIn);
        assertEquals(expectedQuality, item.quality);
    }

    // =========================
    // NORMAL ITEMS
    // =========================

    @Test
    void normalItemLosesOneQuality() {
        assertItemAfterUpdate("Normal Item", 10, 20, 9, 19);
    }

    @Test
    void normalItemLosesTwoQualitiesAfterExpiration() {
        assertItemAfterUpdate("Normal Item", 0, 20, -1, 18);
    }

    @Test
    void alreadyExpiredNormalItemLosesTwoQualities() {
        assertItemAfterUpdate("Normal Item", -1, 20, -2, 18);
    }

    @Test
    void normalItemQualityCannotBecomeNegative() {
        assertItemAfterUpdate("Normal Item", 10, 0, 9, 0);
    }

    @Test
    void normalItemQualityReachesZero() {
        assertItemAfterUpdate("Normal Item", 10, 1, 9, 0);
    }

    @Test
    void normalItemQualityReachesZeroAfterExpiration() {
        assertItemAfterUpdate("Normal Item", 0, 1, -1, 0);
    }

    @Test
    void normalItemWithQualityTwoExpiresAtZero() {
        assertItemAfterUpdate("Normal Item", 0, 2, -1, 0);
    }

    // =========================
    // AGED BRIE
    // =========================

    @Test
    void agedBrieIncreasesQualityByOne() {
        assertItemAfterUpdate("Aged Brie", 10, 20, 9, 21);
    }

    @Test
    void agedBrieIncreasesQualityByTwoAfterExpiration() {
        assertItemAfterUpdate("Aged Brie", 0, 20, -1, 22);
    }

    @Test
    void alreadyExpiredAgedBrieIncreasesQualityByTwo() {
        assertItemAfterUpdate("Aged Brie", -1, 20, -2, 22);
    }

    @Test
    void agedBrieQualityCannotExceedFifty() {
        assertItemAfterUpdate("Aged Brie", 10, 50, 9, 50);
    }

    @Test
    void agedBrieQualityReachesFifty() {
        assertItemAfterUpdate("Aged Brie", 10, 49, 9, 50);
    }

    @Test
    void agedBrieQualityCannotExceedFiftyAfterExpiration() {
        assertItemAfterUpdate("Aged Brie", 0, 49, -1, 50);
    }

    // =========================
    // BACKSTAGE PASSES
    // =========================

    private static final String BACKSTAGE =
            "Backstage passes to a TAFKAL80ETC concert";

    @Test
    void backstagePassIncreasesQualityByOneWhenSellInIsEleven() {
        assertItemAfterUpdate(BACKSTAGE, 11, 20, 10, 21);
    }

    @Test
    void backstagePassIncreasesQualityByTwoWhenSellInIsTen() {
        assertItemAfterUpdate(BACKSTAGE, 10, 20, 9, 22);
    }

    @Test
    void backstagePassIncreasesQualityByTwoWhenSellInIsSix() {
        assertItemAfterUpdate(BACKSTAGE, 6, 20, 5, 22);
    }

    @Test
    void backstagePassIncreasesQualityByThreeWhenSellInIsFive() {
        assertItemAfterUpdate(BACKSTAGE, 5, 20, 4, 23);
    }

    @Test
    void backstagePassIncreasesQualityByThreeWhenSellInIsZero() {
        assertItemAfterUpdate(BACKSTAGE, 0, 20, -1, 0);
    }

    @Test
    void backstagePassQualityCannotExceedFifty() {
        assertItemAfterUpdate(BACKSTAGE, 5, 50, 4, 50);
    }

    @Test
    void backstagePassQualityReachesFifty() {
        assertItemAfterUpdate(BACKSTAGE, 5, 49, 4, 50);
    }

    @Test
    void backstagePassExpiresAndQualityDropsToZero() {
        assertItemAfterUpdate(BACKSTAGE, 0, 20, -1, 0);
    }

    @Test
    void alreadyExpiredBackstagePassHasZeroQuality() {
        assertItemAfterUpdate(BACKSTAGE, -1, 20, -2, 0);
    }

    @Test
    void backstagePassWithZeroQualityRemainsAtZeroAfterExpiration() {
        assertItemAfterUpdate(BACKSTAGE, 0, 0, -1, 0);
    }

    // =========================
    // SULFURAS
    // =========================

    private static final String SULFURAS =
            "Sulfuras, Hand of Ragnaros";

    @Test
    void sulfurasDoesNotChange() {
        assertItemAfterUpdate(SULFURAS, 10, 80, 10, 80);
    }

    @Test
    void sulfurasDoesNotChangeWhenSellInIsZero() {
        assertItemAfterUpdate(SULFURAS, 0, 80, 0, 80);
    }

    @Test
    void sulfurasDoesNotChangeWhenAlreadyExpired() {
        assertItemAfterUpdate(SULFURAS, -1, 80, -1, 80);
    }

    // =========================
    // MULTIPLE ITEMS
    // =========================

    @Test
    void updateQualityUpdatesAllItems() {
        Item normal = new Item("Normal Item", 10, 20);
        Item brie = new Item("Aged Brie", 10, 20);
        Item sulfuras = new Item(SULFURAS, 10, 80);

        GildedRose app = new GildedRose(
                new Item[]{normal, brie, sulfuras}
        );

        app.updateQuality();

        assertEquals(9, normal.sellIn);
        assertEquals(19, normal.quality);

        assertEquals(9, brie.sellIn);
        assertEquals(21, brie.quality);

        assertEquals(10, sulfuras.sellIn);
        assertEquals(80, sulfuras.quality);
    }
}
