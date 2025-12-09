package javaCore.interfaceAndAbstract.interfaces.printers;

public class AdvConsolePrinter implements IPrinter{
    
    @Override
    public void print(String text) {
        System.out.println(text);
        System.out.printf("String length: %d", text.length());
    }
}
