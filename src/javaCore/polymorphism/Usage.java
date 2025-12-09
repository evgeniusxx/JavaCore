package javaCore.polymorphism;

import java.util.Scanner;

public class Usage {
    public static void main(String[] args) {
        Car car = new Car();
        Bike bike = new Bike();
        Boat boat = new Boat();

        Vehicle vehicle;
        System.out.print("Choose a vehicle. 1 for Car, 2 for Bike, 3 for Boat: ");
        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();

        if (choice == 1) {
            vehicle = new Car();
            vehicle.go();
        } else if (choice == 2) {
            vehicle = new Bike();
            vehicle.go();
        } else if (choice == 3) {
            vehicle = new Boat();
            vehicle.go();
        } else {
            System.out.println("you should pick a 1-3 number");
        }

//        Vehicle[] vehicles = {car, bike, boat};
//        for (Vehicle v : vehicles) {
//            v.go();
//        }
    }
}