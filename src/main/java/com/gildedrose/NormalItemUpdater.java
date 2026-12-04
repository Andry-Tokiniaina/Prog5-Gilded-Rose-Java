
package com.gildedrose;

public class NormalItemUpdater implements ItemUpdater {

    private static final int MIN_QUALITY = 0;

    @Override
    public void update(Item item) {
        // Dégradation quotidienne
        if (item.quality > MIN_QUALITY) {
            item.quality--;
        }

        // Le jour passe
        item.sellIn--;

        // Après expiration, la dégradation est doublée
        if (item.sellIn < 0 && item.quality > MIN_QUALITY) {
            item.quality--;
        }
    }
}
