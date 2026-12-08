package ug.scoops;

import java.math.BigDecimal;

public class Flavour {
    private final String name;
    private final BigDecimal price;

    public Flavour(String name, BigDecimal price) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Flavour name must not be blank");
        }

        if (price == null || price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Price must be greater than zero");
        }

        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }
}
