package Design_Patterns.AdapterPattern;
/*
 * Class: PrinterAdapter
 * Purpose: Adapts OldPrinter to NewPrinter interface.
 */

public class PrinterAdapter implements NewPrinter {
    private OldPrinter oldPrinter;
    public PrinterAdapter(OldPrinter oldPrinter) {
        this.oldPrinter=oldPrinter;
    }

    @Override
    public void print() {
        oldPrinter.oldPrint();
    }
}