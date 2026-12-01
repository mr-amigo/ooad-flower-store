package ua.edu.ucu.apps.flowerstore.flower;

/**
 * Flower colours, each with its hex code. An enum lets only these values through: a
 * {@code setColor(String)} would accept "red", "#f00", "" or "banana" alike.
 */
public enum FlowerColor {
    RED("#FF0000"),
    BLUE("#0000FF"),
    WHITE("#FFFFFF"),
    YELLOW("#FFFF00");

    private final String code;

    FlowerColor(String code) {
        this.code = code;
    }

    @Override
    public String toString() {
        return code;
    }
}
