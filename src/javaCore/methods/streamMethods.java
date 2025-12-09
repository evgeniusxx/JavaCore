package javaCore.methods;

import java.util.Arrays;
import java.util.Comparator;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class streamMethods {

    public static void main(String[] args) {

        /* Способы создать стрим */

        // работает с любыми типами данных, коллекциями и массивами
        Stream.of("п", "р", "и", "в", "е", "т");
        // генерация потока рандомных чисел
        Stream.generate(Math::random)
                .limit(5)
                .map(n -> n * 10)
                .map(Math::round)
                .forEach(System.out::println); // 5 рандомных чисел
        // для работы с примитивами, имеет встроенные методы для них
        IntStream.of(1, 2, 3, 4, 5);
        IntStream.range(0, 4); // [0,1,2,3] - можно использовать для индексирования элементов массива
        IntStream.rangeClosed(0, 4); // [0,1,2,3,4]
        // стрим из массива
        Arrays.stream(new String[]{"a", "b", "c"});

        /* Промежуточные операции*/

        // посмотреть на элементы потока для отладки
        Stream.of("a", "b", "c")
                .peek(System.out::println); // a b c
        // изменить каждый элемент потока, операция над каждым из них
        Stream.of(1, 2, 3)
                .map(n -> n * 2)
                .map(String::valueOf); // ["2", "4", "6"]
        Stream.of("1234", "231", "32")
                .mapToInt(String::length); // [4, 3, 2] - превращает стрим объектов в стрим примитивов(int)
        IntStream.of(1, 2, 3)
                .mapToObj(String::valueOf); // ["1", "2", "3"] - превращает стрим примитивов в стрим объектов
        // превращает стрим примитивных int в стрим объектов Integer
        IntStream.of(1, 2, 3, 4)
                .boxed()
                .toList(); // [1, 2, 3, 4] - list объектов
        // фильтрация элементов
        Stream.of(1, 2, 3, 4, 5)
                .filter(n -> n < 4); // [1, 2, 3]
        // удалить дубликаты
        Stream.of(1, 2, 3, 2, 4, 2, 5)
                .distinct(); // [1, 2, 3, 4, 5]
        // сортировка элементов
        Stream.of(4, 2, 3, 5, 1)
                .sorted(); // [1, 2, 3, 4, 5]
        Stream.of(4, 2, 3, 5, 1)
                .sorted(Comparator.reverseOrder()); // [5, 4, 3, 2, 1]
        // ограничить число элементов потока
        Stream.of(1, 2, 3, 4, 5, 6)
                .limit(3); // [1, 2, 3]
        // развернуть двумерный массив
        Arrays.stream(new Integer[][]{{1, 2, 3}, {4, 5}})
                .flatMap(Arrays::stream); // [1, 2, 3, 4, 5]
        // chars() возвращает IntStream — поток целых чисел (тип int), где каждый элемент — UTF-16 code unit (значение char, но в виде int).
        String.valueOf(1_234_567)
                .chars()               // IntStream: 49,50,51,52,53,54,55
                .map(c -> c - '0') // IntStream: 1,2,3,4,5,6,7
                .toArray();           // int[] {1,2,3,4,5,6,7}

        /* Терминальные операции*/

        // Собрать элементы потока и преобразовать их к нужному типу. В collect всегда передается Collectors
        Stream.of("a", "b", "c")
                .collect(Collectors.joining()); // "abc"
        // итерация по каждому элементу
        Stream.of("a", "b", "c")
                .forEach(System.out::println);
        // узнать количество элементов стрима
        Stream.of("a", "b", "c")
                .count(); // 3
        // сумма элементов
        Stream.of(1, 2, 3, 4, 5)
                .mapToInt(Integer::valueOf).sum(); // 15
        // найти и получить min/max
        Stream.of(4, 2, 3, 5, 1)
                .min(Comparator.naturalOrder())
                .get(); // 1
        Stream.of("a", "bb", "ccc")
                .max(Comparator.comparingInt(String::length))
                .get(); // "ccc"
        // найти первый подходящий элемент
        Stream.of(1, 2, 3, 4, 5)
                .filter(e -> e % 2 == 0)
                .findFirst()
                .get();
        // находит любой подходящий элемент, применяется для параллельных потоков
        // в отличие от findFirst() этот элемент не обязательно будет первым в списке
        Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
                .filter(e -> e % 2 == 0)
                .parallel()
                .findAny()
                .get();
        // все соответствуют условию
        Stream.of(1, 2, 3, 4, 5)
                .allMatch(e -> e > 0); // true
        // все НЕ соответствуют условию
        Stream.of(-1, -2, -3, -4, -5)
                .noneMatch(e -> e > 0); // true
        // хотя бы 1 соответствует условию
        Stream.of(1, 2, 3, 4, 5)
                .anyMatch(e -> e > 5); // false
        // сведение элементов к одному значению
        Stream.of(1, 2, 3, 4, 5)
                .reduce(0, Integer::sum); // 15
        
        
        Stream.of("moose".split("")).count();

    }
}
    