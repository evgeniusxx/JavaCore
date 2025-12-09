package dataStructures.Queues;

import java.util.ArrayDeque;
import java.util.Deque;

public class deque {
    public static void main(String[] args) {
        // Двусторонняя очередь, сохраняет порядок элементов;
        // Работает быстрее, чем LinkedList как LIFO и FIFO

        Deque<Integer> queue = new ArrayDeque<>();
        // Добавить элемент в конец. Без исключений, возвращает true/false
        queue.offer(1);
        queue.offer(2);
        // Посмотреть первый элемент без удаления
        queue.peek(); // 1
        // Удалить первый элемент и возвращает его, либо null если пусто
        queue.poll(); // 1
        queue.poll(); // null


        Deque<Integer> stack = new ArrayDeque<>();
        // Добавить элемент на вершину стэка
        stack.push(1);
        stack.push(2);
        // Посмотреть последний добавленный элемент
        stack.peek(); // 2
        // Удалить последний добавленный элемент и вернуть его
        stack.pop(); // 2
    }
}
