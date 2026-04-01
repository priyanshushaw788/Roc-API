package MultiThreading;

public class Main {
    static class ExtraThread2 implements Runnable

    {
        public void run()
        {

        }
    }
static class ExtraThread extends Thread {


         @Override
        public void run() {//This behaves like a main function and runs at the start of the creation of thread
//            while(1>0)
//            {
//                System.out.println("I am in the Extra thread created");
//            }
        }
    }
    public static void main(String[] args) {
Thread t2 = new Thread(new ExtraThread2());
t2.start();

        //This is a thread going on...
        //Creating a new thread
        ExtraThread newThread = new ExtraThread();
        newThread.start();

        try {

                Thread.sleep(5000);
                int a=3;
                while(a>0){
                    System.out.println("I am in main statement");
                    a--;
                }

                System.out.println("Sleeping for 5ms");


        }
        catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        newThread.getName();
boolean isAlive=newThread.isAlive();
int priority=newThread.getPriority();

    }
}
