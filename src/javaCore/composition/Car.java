package javaCore.composition;

public class Car {
    private final String model;
    private final int year;
    private final Engine engine;

    Car(String model, int year, String engineType) {
        this.model = model;
        this.year = year;
        this.engine = new Engine(engineType);
    }

    void start() {
        this.engine.start();
        System.out.printf("the %s is running%n", this.getModel());
    }

    String getModel() {
        return this.model;
    }

    int getYear() {
        return this.year;
    }

    Engine getEngine() {
        return this.engine;
    }
}
