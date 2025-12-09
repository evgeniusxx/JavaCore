package javaCore.gettersAndSetters;

public class Usage {
    public static void main(String[] args) {
        Car car = new Car("polo", "white", 2_000);
        System.out.printf("%s %s %s%n", car.getModel(), car.getColor(), car.getPrice());
        car.setColor("red");
        car.setPrice(1_500);
        System.out.printf("%s %s %s%n", car.getModel(), car.getColor(), car.getPrice());
    }
}
