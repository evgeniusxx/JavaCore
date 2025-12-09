/*  
Интерфейс — это контракт, который реализуется в некотором классе. 

1. У интерфейса не может быть состояния, поэтому в нем нельзя использовать изменяемые поля экземпляра. 
В интерфейсе могут быть только public неизменяемые final-поля.

2. Абстрактный класс связывает между собой и объединяет классы, имеющие очень близкую связь. 
В то же время, один и тот же интерфейс могут реализовать классы, у которых вообще нет ничего общего.
*/


package javaCore.interfaceAndAbstract.interfaces;

import javaCore.interfaceAndAbstract.interfaces.printers.AdvConsolePrinter;
import javaCore.interfaceAndAbstract.interfaces.printers.ConsolePrinter;
import javaCore.interfaceAndAbstract.interfaces.printers.IPrinter;
import javaCore.interfaceAndAbstract.interfaces.readers.IReader;
import javaCore.interfaceAndAbstract.interfaces.readers.PredefinedReader;

public class Usage {
    public static void main(String[] args) {
        final IReader reader = new PredefinedReader("dasdasd:) 3213ecz:):)):)ccgjgkgh):)");
        final IPrinter printer = new ConsolePrinter();
        final IPrinter advPrinter = new AdvConsolePrinter();
        final Replacer replacer = new Replacer(reader, printer);
        final Replacer advReplacer = new Replacer(reader, advPrinter);
        replacer.replace();
        advReplacer.replace();
    }
}

