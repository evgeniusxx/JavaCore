package javaCore.inheritance.superKeyword;

public class Person {
    String firstname;
    String lastname;
    
    public Person(String firstname, String lastname) { // конструктор
        this.firstname = firstname;
        this.lastname = lastname;
    }

    public void showName() {
        System.out.println(this.firstname + " " + this.lastname);
    }

    public void sayHello() {
        System.out.println("Hi, i'm person");
    }
}
