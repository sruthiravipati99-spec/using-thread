public class helloworldprinter implements Runnable {

    int i;

   public helloworldprinter(int i){
        this.i = i;
    }

    @Override
    public void run() {
        // System.out.println("hello world printer -> "+Thread.currentThread().getName());
        System.out.println(i +" -> "+Thread.currentThread().getName());
    }

    }
