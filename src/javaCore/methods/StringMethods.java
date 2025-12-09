// Каждая строка это объект класса String. 
// Методы этого класса не мутируют строку на которой они вызываются - они создают новую строку.

package javaCore.methods;

import java.util.Arrays;

public class StringMethods {

    String str = "привет! Как ты, Кнопа?";

    public static void main(String[] args) {
        StringMethods str = new StringMethods();
        str.printMethods();
    }

    public void printMethods() {
        System.out.println("Длина строки " + str.length()); // 22

        // charAt
        System.out.println("Первый символ в строке: " + str.charAt(0)); // п
        System.out.println("Последний символ в строке: " + str.charAt(str.length() - 1)); // ?

        // indexOf, lastIndexOf
        System.out.println("Индекс первой буквы 'а': " + str.indexOf('а')); // 9
        System.out.println("Индекс последней буквы 'а': " + str.lastIndexOf('а')); // 20

        // substring
        System.out.println("Часть строки с 7 по 12: " + str.substring(7, 12)); // Как

        // contains
        System.out.println("В строке есть подстрока?: " + str.contains("кнопа")); // false т.к. зависит от регистра

        // replace/replaceAll
        System.out.println("Замена всех букв Е на буквы Ё: " + "Параллелепипед".replaceAll("е", "ё")); // Параллёлёпипёд

        // split
        System.out.println(Arrays.toString("привет".split(" "))); // разбивает строку по пробелу
        System.out.println(Arrays.toString("привет".split(""))); // развивает строку по символам

        // String.join
        System.out.println("Объединение символов в строку: " + String.join("-", "привет".split("")));

        // startsWith, endsWith
        System.out.println("Строка начинается с 'привет'?: " + str.startsWith("привет")); // true
        System.out.println("Строка заканчивается на 'а'?: " + str.endsWith("а")); // false

        // isEmpty
        System.out.println("Строка пустая?: " + "".isEmpty()); // true

        // repeat
        System.out.println("Повторение строки 'ha' 3 раза: " + "ha".repeat(3));

        // chars возвращает IntStream — поток целых чисел UTF-16 (тип int). Пропустит пустую строку
        " ".chars().forEach(System.out::println);
    }

}
