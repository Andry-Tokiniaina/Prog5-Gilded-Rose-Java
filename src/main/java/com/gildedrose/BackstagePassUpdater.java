
package com.gildedrose;

public class BackstagePassUpdater implements ItemUpdater {

    private static final int MIN_QUALITY = 0;
    private static final int MAX_QUALITY = 50;

    private static final int FIRST_THRESHOLD = 11;
    private static final int SECOND_THRESHOLD = 6;

    @Override
    public void update(Item item) {
        if (item.quality < MAX_QUALITY) {
            item.quality++;

            if (item.sellIn < FIRST_THRESHOLD && item.quality < MAX_QUALITY) {
                item.quality++;
            }

            if (item.sellIn < SECOND_THRESHOLD && item.quality < MAX_QUALITY) {
                item.quality++;
            }
        }

        item.sellIn--;

        // Après le concert, les billets ne valent plus rien
        if (item.sellIn < 0) {
            item.quality = MIN_QUALITY;
        }
    }
}
