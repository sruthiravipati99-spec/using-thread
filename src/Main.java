//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.


import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    public static void main(String[] args) {

      // System.out.println(Thread.currentThread().getName());
        // helloworldprinter task = new helloworldprinter();
         //   Thread t = new Thread(task);
         //      t.start();

         // for(int i =1;i<=1000000;i++) {

         //      helloworldprinter h = new helloworldprinter(i);

         //      Thread t1 = new Thread(h);

         //     t1.start();
        //  }


        //ExecutorService es1 = Executors.newFixedThreadPool(10);
         //    for(int i =1;i<=10000;i++) {

              //    helloworldprinter h = new helloworldprinter(i);

               //   es1.execute(h);

                //    if(i == 900) {
                  //      System.out.println();

                 //   }
           //  }

         ExecutorService es2 =  Executors.newCachedThreadPool();

        for(int i =1;i<=1000000;i++) {
            Runnable h = new helloworldprinter(i);
              es2.execute(h);

            if(i == 600000){
                System.out.println();
            }
        }
    }
}