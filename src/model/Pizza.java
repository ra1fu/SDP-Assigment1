package model;

import java.util.ArrayList;
import java.util.List;

public class Pizza {
    private final String dough;
    private final String sauce;
    private final String cheese;
    private final List<String> toppings;
    private final boolean stuffedCrust;

    private Pizza(Builder builder) {
        this.dough = builder.dough;
        this.sauce = builder.sauce;
        this.cheese = builder.cheese;
        this.toppings = builder.toppings;
        this.stuffedCrust = builder.stuffedCrust;
    }

    @Override
    public String toString() {
        return "Pizza{" +
                "dough='" + dough + '\'' +
                ", sauce='" + sauce + '\'' +
                ", cheese='" + cheese + '\'' +
                ", toppings=" + toppings +
                ", stuffedCrust=" + stuffedCrust +
                '}';
    }

    public static class Builder {
        private String dough;
        private String sauce;
        private String cheese;
        private List<String> toppings = new ArrayList<>();
        private boolean stuffedCrust = false;

        public Builder setDough(String dough) {
            this.dough = dough;
            return this;
        }

        public Builder setSauce(String sauce) {
            this.sauce = sauce;
            return this;
        }

        public Builder setCheese(String cheese) {
            this.cheese = cheese;
            return this;
        }

        public Builder addTopping(String topping) {
            this.toppings.add(topping);
            return this;
        }

        public Builder enableStuffedCrust() {
            this.stuffedCrust = true;
            return this;
        }

        public Pizza build() {
            if (dough == null) {
                throw new IllegalStateException("Dough must be specified!");
            }
            if (sauce == null) {
                sauce = "Tomato";
            }
            return new Pizza(this);
        }
    }
}

