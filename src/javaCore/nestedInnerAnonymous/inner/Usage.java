package javaCore.nestedInnerAnonymous.inner;

public class Usage {
    /* Inner non-static classes - это классы, которые создаются внутри других классов
    Особенности:
    Доступ к полям внешнего класса, в том числе private
    Доступ внешнего класса к внутреннему.
    Объекты внутренних классов можно создать только в том классе, в котором они определены:
        Outer.Inner myClass = new Outer().new Inner();
    У внутреннего класса не может быть статических переменных и методов
     */

    public static void main(String[] args) {
        final Account myAcc = new Account("213qwe123", "Eugene");
        final Account.Card myCard = myAcc.new Card("0000 0000 0000 0000");
        
        System.out.println("до пополнения: " + myAcc.getAmount());
        
        myCard.topup(1500);
        System.out.println("после пополнения: " + myAcc.getAmount());
        
        myCard.withdraw(1000);
        System.out.println("после вывода: " + myAcc.getAmount());
    }
}
