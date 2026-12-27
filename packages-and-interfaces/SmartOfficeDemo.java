
interface Printable {
    void printDocument(String document);
}

interface Scannable {
    void scanDocument(String document);
}

interface Faxable {
    void sendFax(String number);
}

class MultiFunctionPrinter implements Printable, Scannable, Faxable {

    public void printDocument(String document) {
        System.out.println("Printing document: " + document);
    }

    public void scanDocument(String document) {
        System.out.println("Scanning document: " + document);
    }

    public void sendFax(String number) {
        System.out.println("Sending fax to: " + number);
    }

    void showStatus() {
        System.out.println("Multi-function printer is ready.");
    }
}

public class SmartOfficeDemo {

    public static void main(String[] args) {

        MultiFunctionPrinter printer = new MultiFunctionPrinter();

        printer.showStatus();

        Printable p = printer;
        Scannable s = printer;
        Faxable f = printer;

        p.printDocument("Project_Report.pdf");
        s.scanDocument("Identity_Card.pdf");
        f.sendFax("9876543210");
    }
}
