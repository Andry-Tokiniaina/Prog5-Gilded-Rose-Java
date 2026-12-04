
package com.gildedrose;

class GildedRose {

    // Item names
    private static final String AGED_BRIE = "Aged Brie";
    private static final String BACKSTAGE_PASS =
            "Backstage passes to a TAFKAL80ETC concert";
    private static final String SULFURAS = "Sulfuras, Hand of Ragnaros";

    // Quality and sellIn values
    private static final int MIN_QUALITY = 0;
    private static final int MAX_QUALITY = 50;

    private static final int BACKSTAGE_DOUBLE_INCREASE_THRESHOLD = 11;
    private static final int BACKSTAGE_TRIPLE_INCREASE_THRESHOLD = 6;

    Item[] items;

    public GildedRose(Item[] items) {
        this.items = items;
    }

    public void updateQuality() {
        for (int i = 0; i < items.length; i++) {
            if (!items[i].name.equals(AGED_BRIE)
                    && !items[i].name.equals(BACKSTAGE_PASS)) {

                if (items[i].quality > MIN_QUALITY) {
                    if (!items[i].name.equals(SULFURAS)) {
                        items[i].quality -= 1;
                    }
                }

            } else {
                if (items[i].quality < MAX_QUALITY) {
                    items[i].quality += 1;

                    if (items[i].name.equals(BACKSTAGE_PASS)) {
                        if (items[i].sellIn < BACKSTAGE_DOUBLE_INCREASE_THRESHOLD) {
                            if (items[i].quality < MAX_QUALITY) {
                                items[i].quality += 1;
                            }
                        }

                        if (items[i].sellIn < BACKSTAGE_TRIPLE_INCREASE_THRESHOLD) {
                            if (items[i].quality < MAX_QUALITY) {
                                items[i].quality += 1;
                            }
                        }
                    }
                }
            }

            if (!items[i].name.equals(SULFURAS)) {
                items[i].sellIn -= 1;
            }

            if (items[i].sellIn < 0) {
                if (!items[i].name.equals(AGED_BRIE)) {

                    if (!items[i].name.equals(BACKSTAGE_PASS)) {
                        if (items[i].quality > MIN_QUALITY) {
                            if (!items[i].name.equals(SULFURAS)) {
                                items[i].quality -= 1;
                            }
                        }
                    } else {
                        items[i].quality = MIN_QUALITY;
                    }

                } else {
                    if (items[i].quality < MAX_QUALITY) {
                        items[i].quality += 1;
                    }
                }
            }
        }
    }
}
