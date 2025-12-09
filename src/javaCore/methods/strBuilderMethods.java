package javaCore.methods;

public class strBuilderMethods {

    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("i love java");

        // добавление строки в конец, возвращает this, поэтому можно делать метод чейнинг
        sb.append(" so much");

        // вставить в середину.
        sb.insert(7, "you "); // i love you java

        // удалить диапазон символов
        sb.delete(7, 11); // i love java

        // удалить конкретный 1 символ
        sb.deleteCharAt(0); // love java

        // заменить диапазон
        sb.replace(0, sb.length(), "i learn java"); // i learn java

        // развернуть строку
        sb.reverse(); // avaj nrael i

        //
        sb.reverse();
        sb.setCharAt(0, 'I'); // I learn java

        // получить длину
        System.out.println(sb.length()); // 12

        // текущая ёмкость внутреннего буфера
        System.out.println(sb.capacity());

        // гарантировать минимум capacity (полезно перед большим набором данных)
        int x = 50;
        sb.ensureCapacity(x);

        // получить String. Это копия содержимого в новый String. Создает новый объект!
        sb.toString();

        // возвращает последовательность символов
        sb.subSequence(0, 4); // I le

        // возвращает подстроку
        sb.substring(4, 7);
        System.out.println(sb.substring(8, 12)); // java

        // установить длину строки(можно ее очистить, чтобы не создавать новый объект sb)
        sb.setLength(0); // ""

        // проверка на палиндром
        System.out.println("Довод".equalsIgnoreCase(sb.append("довод").reverse().toString())); // true
    }
}
