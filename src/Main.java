import Model.wallet;
import sun.java2d.loops.GraphicsPrimitive;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        wallet w=new wallet(1000);
        Thread placethread =new Thread(()->{
            w.placebet(100);
            System.out.println("Bet Placed");

        });
        Thread winthread=new Thread(()->{
            w.winamount(200);
            System.out.println("Bet Win");
        });
        System.out.println(w.getbalance());
        placethread.start();
        winthread.start();
       // placethread.join();
        //winthread.join();

        System.out.println(w.getbalance());


    }
}