public class MyRunnable implements Runnable{

    //implementing is mean something like signing a contracts, we have to override any required methods

    @Override
    public void run() { // any code I want to run on a separate thread, within the run method
        for(int i = 1; i <= 10; i++){

            try{
                Thread.sleep(1000); // thread refers to the current thread that we are working with
            }
            catch(InterruptedException e){
                System.out.println("Thread was interrupted");
            }
            if(i == 10){
                System.out.println("Time is up!");
                System.exit(0); // this will end the program 0
            }
        }
    }

}
