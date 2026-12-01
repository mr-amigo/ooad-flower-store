package ua.edu.ucu.apps.flowerstore.decorator;

import ua.edu.ucu.apps.flowerstore.store.Item;

/** Puts an item in a basket: +4. */
public class BasketDecorator extends ItemDecorator {
    private static final double PRICE = 4;

    public BasketDecorator(Item item) {
        super(item);
    }

    @Override
    protected double extraPrice() {
        return PRICE;
    }

    @Override
    protected String extraDescription() {
        return "in a basket";
    }
}
