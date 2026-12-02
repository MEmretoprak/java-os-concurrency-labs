class NewThread implements Runnable {
    String name;
    Thread thread;

    NewThread(String name) {
        this.name = name;
        // Runnable nesnesini (this) parametre olarak alan bir Thread oluşturuyoruz
        thread = new Thread(this, name); 
        System.out.println("Yeni thread: " + thread + " olusturuldu");
        thread.start(); // Thread'i başlatıyoruz
    }

    @Override
    public void run() {
        try {
            for (int j = 5; j > 0; j--) {
                System.out.println(name + ": " + j);
                // Her adımda 1 saniye (1000ms) uyutuyoruz 
                Thread.sleep(1000); 
            }
        } catch (InterruptedException e) {
            System.out.println(name + " kesintiye ugradi");
        }
        System.out.println(name + " cikiliyor.");
    }
}

public class ThreadExample2 {
    public static void main(String args[]) {
        // Üç farklı thread oluşturuyoruz
        new NewThread("Thread 1");
        new NewThread("Thread 2");
        new NewThread("Thread 3");

        try {
            // Ana thread'i diğerleri bitene kadar bekletiyoruz
            Thread.sleep(8000);
        } catch (InterruptedException e) {
            System.out.println("Main Thread kesintiye ugradi");
        }
        System.out.println("Main Thread'den cikiliyor");
    }
}