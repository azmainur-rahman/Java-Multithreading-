public class Main {
    public static void main(String[] args) {

        Printer oddPrinter = new Printer("Odd Printer", 1, 1000, true);
        Printer evenPrinter = new Printer("Even Printer", 1, 1000, false);

        oddPrinter.start();
        evenPrinter.start();
    }
}
