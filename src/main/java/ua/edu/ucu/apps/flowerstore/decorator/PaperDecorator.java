package ua.edu.ucu.apps.flowerstore.decorator;

import ua.edu.ucu.apps.flowerstore.store.Item;

/** Wraps an item in paper: +13. */
public class PaperDecorator extends ItemDecorator {
    private static final double PRICE = 13;

    public PaperDecorator(Item item) {
        super(item);
    }

    @Override
    protected double extraPrice() {
        return PRICE;
    }

    @Override
    protected String extraDescription() {
        return "wrapped in paper";
    }
}
