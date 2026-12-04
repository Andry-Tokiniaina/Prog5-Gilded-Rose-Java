
package com.gildedrose;

class GildedRose {

    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASS =
            "Backstage passes to a TAFKAL80ETC concert";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";
    private static final String CONJURED_PREFIX = "Conjured";

    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (Item item : items) {
            ItemUpdater updater = getUpdater(item);
            updater.update(item);
        }
    }

    private ItemUpdater getUpdater(Item item) {
        // 1. Objets spéciaux
        switch (item.name) {
            case AGED_BRIE:
                return new AgedBrieUpdater();

            case BACKSTAGE_PASS:
                return new BackstagePassUpdater();

            case SULFURAS:
                return new SulfurasUpdater();

            default:
                break;
        }

        // 2. Objets Conjured
        if (item.name.startsWith(CONJURED_PREFIX)) {
            return new ConjuredItemUpdater();
        }

        // 3. Objets normaux
        return new NormalItemUpdater();
    }
}
