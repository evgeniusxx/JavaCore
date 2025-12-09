package javaCore.nestedInnerAnonymous.anonymous;

public class Usage {
    // Анонимный класс создается 1 раз, без возможности его переиспользовать и неявно наследуется от класса, на котором создан
    // Он может наследоваться от абстрактного класса/интерфейса и обязан оверрайдить его методы

    public static void main(String[] args) {
        final IPrinter printer = new IPrinter() {
            @Override
            public void printText() {
                System.out.println("12345");
            }
        };
        
        // Краткая запись через лямбду
        final IPrinter printer1 = () -> System.out.println("через лямбду");

        printer.printText();
        printer1.printText();
    }
}
