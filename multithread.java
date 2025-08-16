import java.io.*;
class RealTimeClock implements Runnable {
    private volatile boolean running = true;
    public void run() {
        while (running) {
            try {
                Thread.sleep(1000); // Sleep for 1 second
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println(java.time.LocalTime.now()); // Print the current time
        }
    }
    public void stop() {
        running = false;
    }
}
public class multithread{
    public static void main(String[] args) {
        RealTimeClock clock = new RealTimeClock();
        Thread clockThread = new Thread(clock);
        clockThread.start(); // Start the clock thread
        try {
            Thread.sleep(10000); // Let the clock run for 10 seconds
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        clock.stop(); // Stop the clock
        try {
            clockThread.join(); // Wait for the clock thread to finish
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Clock stopped.");
    }
}
