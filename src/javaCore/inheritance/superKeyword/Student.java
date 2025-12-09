package javaCore.inheritance.superKeyword;

public class Student extends Person {
    double gpa;
    
    public Student(String firstname, String lastname, double gpa) {
        super(firstname, lastname); // вызов конструктора родителя
        this.gpa = gpa;
    }
    void showGpa() {
        System.out.printf("%s's gpa is %.1f %n", this.firstname, this.gpa);
    }
    @Override // переопределение метода родителя
    public void sayHello() {
        System.out.println("Hi, i'm student");
    }
    
    public void greet() {
        super.sayHello(); // вызов метода родителя
        this.sayHello(); // вызов метода текучего класса
    }
}
