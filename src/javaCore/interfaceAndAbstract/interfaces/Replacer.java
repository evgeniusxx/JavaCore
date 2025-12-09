package javaCore.interfaceAndAbstract.interfaces;

import javaCore.interfaceAndAbstract.interfaces.printers.IPrinter;
import javaCore.interfaceAndAbstract.interfaces.readers.IReader;

public class Replacer {
    private final IReader reader;
    private final IPrinter printer;

    public Replacer(final IReader reader, final IPrinter printer) {
        this.reader = reader;
        this.printer = printer;
    }

    public void replace() {
        final String text = reader.read();
        final String replacedText = text.replace(":)", "=)");
        printer.print(replacedText);
    }
}
