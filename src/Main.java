//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("hello world -> "+Thread.currentThread().getName());

         // helloworldprinter printer = new helloworldprinter();

            Runnable printer1 = new helloworldprinter();

             printer1.run();

            Thread t1 = new Thread(printer1);// thread is created and passing task

               t1.start();// ask thread to run task func

    }
}