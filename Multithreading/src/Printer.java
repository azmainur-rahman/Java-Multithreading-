public class Printer extends Thread {
    private String title;
    private int start;
    private int end;
    private boolean isOdd;

    public Printer(String title, int start, int end, boolean isOdd) {
        this.title = title;
        this.start = start;
        this.end = end;
        this.isOdd = isOdd;
    }

    @Override
    public void run() {
        print();
    }

    public void print() {
        for (int i = start; i <= end; i++)
        {
            if (isOdd && i % 2 != 0) {
                System.out.println(title + " " + i);
            } else if (!isOdd && i % 2 == 0) {
                System.out.println(title + " " + i);
            }
        }
    }
}
