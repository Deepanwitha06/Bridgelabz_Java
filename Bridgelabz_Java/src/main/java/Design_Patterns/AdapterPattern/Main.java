package Design_Patterns.AdapterPattern;
/*
 * Class: Main
 * Purpose: Demonstrates Adapter Pattern.
 */

public class Main {
    public static void main(String[] args) {
        OldPrinter oldPrinter = new OldPrinter();

        NewPrinter adapter = new PrinterAdapter(oldPrinter);

        adapter.print();
    }
}