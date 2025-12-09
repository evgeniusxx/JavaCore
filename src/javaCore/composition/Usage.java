/* 
Композиция — это жесткая форма отношения, при которой компонент не может существовать без своего основного объекта. 
Если основной объект уничтожается, уничтожаются и его компоненты.
Тип отношения PART-OF
*/

package javaCore.composition;

public class Usage {
    public static void main(String[] args) {
        Car car = new Car("Corvette", 2025, "V8");
        System.out.printf("%s %d %s%n", car.getModel(), car.getYear(), car.getEngine().type);
        car.start();
    }
}
