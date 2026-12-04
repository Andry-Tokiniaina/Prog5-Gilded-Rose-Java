
package com.gildedrose;

public class AgedBrieUpdater implements ItemUpdater {

    private static final int MAX_QUALITY = 50;

    @Override
    public void update(Item item) {
        if (item.quality < MAX_QUALITY) {
            item.quality++;
        }

        item.sellIn--;

        if (item.sellIn < 0 && item.quality < MAX_QUALITY) {
            item.quality++;
        }
    }
}
