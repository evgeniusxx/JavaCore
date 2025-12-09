/*
Агрегация — это отношение, когда один объект является частью другого объекта, но может также существовать сам по себе.
Для реализации агрегации один класс содержит ссылку на другой класс в качестве члена данных. 
Тип отношения "HAS-A"
 */

package javaCore.aggregation;

public class Usage {
    public static void main(String[] args) {
        Book book1 = new Book("Fellowship of the ring", 423);
        Book book2 = new Book("The two towers", 352);
        Book book3 = new Book("The return of the king", 416);


        Book[] books = {book1, book2, book3};
        Library library = new Library("NYC Public Library", 1897, books);
        library.displayInfo();
        System.out.println(library.hashCode());
    }
}
