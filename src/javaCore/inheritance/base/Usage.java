package javaCore.inheritance.base;

public class Usage {
    public static void main(String[] args) {

        Dog dog = new Dog();
        Cat cat = new Cat();
        Plant plant = new Plant();

        cat.eat();
        dog.speak();
        plant.photosynthesize();

        System.out.println(dog.isAlive);
        System.out.println(plant.isAlive);
    }
}
