
package com.gildedrose;

public class ConjuredItemUpdater implements ItemUpdater {

    private static final int MIN_QUALITY = 0;
    private static final int QUALITY_DECREMENT = 2;

    @Override
    public void update(Item item) {
        // Dégradation quotidienne de 2 points
        item.quality = Math.max(
                MIN_QUALITY,
                item.quality - QUALITY_DECREMENT
        );

        item.sellIn--;

        // Dégradation supplémentaire après expiration
        if (item.sellIn < 0) {
            item.quality = Math.max(
                    MIN_QUALITY,
                    item.quality - QUALITY_DECREMENT
            );
        }
    }
}
