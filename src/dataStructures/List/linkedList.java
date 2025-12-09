package dataStructures.List;

import java.util.LinkedList;

public class linkedList {

    public static void main(String[] args) {
        // LinkedList реализует интерфейсы List и Deque
        // быстрая вставка и удаление, но медленный случайный доступ
        // У него есть методы для работы как с очередью (FIFO) или стеком (LIFO), но он медленнее ArrayDeque так как создает много узлов
        LinkedList<String> llist = new LinkedList<>();
        
        // добавление элемента в конец списка 
        llist.add("i"); // O(1)
        llist.add("love");
        llist.add("java");
        // получение первого и последнего элемента списка
        llist.get(1); // O(n)
        llist.getFirst(); // O(1)
        llist.getLast(); // O(1)
        // посмотреть первый элемент, не удаляя
        llist.peek(); // O(1)
        // добавить элемент в начало(как стек LIFO)
        llist.push("hi");
        // удалить элемент из начала(как стек LIFO)
        llist.pop();
        // вернуть и удалить первый элемент списка
        llist.poll();
    }
}
