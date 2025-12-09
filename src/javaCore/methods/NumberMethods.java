package javaCore.methods;

public class NumberMethods {
    public static void main(String[] args) {

        // приведение типов через классы-обертки
        int i = Integer.parseInt("123"); // 123
        double d = Double.parseDouble("3.14"); // 3.14
        String s = Integer.toString(123); // "123"
        String s2 = String.valueOf(3.14); // "3.14", любой тип -> строка

        int x = 10, y = 20;
        // проверка и сравнение
        System.out.println(Integer.max(x, y)); // 20
        System.out.println(Integer.min(x, y)); // 10
        System.out.println(Integer.compare(x, y)); // -1
        /* 
            если x==y, то 0
            если x>y, то 1
            если x<y, то -1    
         */

        // математические методы
        System.out.println(Math.max(5, 10)); // 10
        System.out.println(Math.min(5, 10)); // 5
        System.out.println(Math.sqrt(16)); // 4.0
        System.out.println(Math.cbrt(27)); // 3.0
        System.out.println(Math.ceil(3.1)); // 4.0
        System.out.println(Math.floor(5.9)); // 5.0
        System.out.println(Math.round(2.5)); // 3
        System.out.println(Math.abs(-1)); // 1
        System.out.println(Math.round(Math.random() * 10)); // случайное число от 0 от 9
        System.out.println(Math.log10(49) / Math.log10(7)); // 2.0
    }
}
