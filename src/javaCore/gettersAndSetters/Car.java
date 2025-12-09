package javaCore.gettersAndSetters;

public class Car {
    final private String model;
    private int price;
    private String color;

    Car(String model, String color, int price) {
        this.model = model;
        this.color = color;
        this.price = price;
    }

    String getModel() {
        return this.model;
    }

    String getColor() {
        return this.color;
    }

    String getPrice() {
        return "$" + this.price;
    }

    void setColor(String color) {
        this.color = color;
    }

    void setPrice(int price) {
        if (price < 0) {
            System.out.println("the price cant be less than 0");
        } else {
            this.price = price;
        }
    }
}
