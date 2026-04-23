public class helloworldprinter implements Runnable {
    @Override
    public void run() {
        System.out.println("hello world printer -> "+Thread.currentThread().getName());

    }
}