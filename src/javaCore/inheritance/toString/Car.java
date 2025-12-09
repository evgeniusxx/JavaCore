package javaCore.inheritance.toString;

public class Car extends Transport {
    String make;
    int year;

    public Car(String make, int year) {
        this.make = make;
        this.year = year;
    }

    @Override
    public String toString() {
        return "This " + this.make + " was manufactured in " + this.year + " but the transport was created in " + Transport.year;
    }
}
