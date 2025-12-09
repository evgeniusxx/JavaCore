package javaCore.inheritance.superKeyword;

public class Usage {
    public static void main(String[] args) {
        Person person = new Person("John", "Dickson");
        person.showName();
        Student student = new Student("chlen", "huev", 1.3);
        student.showName();
        student.showGpa();
        student.greet();
    }
}
