// Thread sınıfını extend ederek (genişleterek) oluşturuyoruz
public class ThreadExample1 extends Thread {
    
    // Thread'in ne iş yapacağını run() metodu içinde belirliyoruz
    @Override
    public void run() {
        int a = 10; 
        int b = 12; 
        int result = a + b; 
        
        System.out.println("Thread calismaya basladi.."); 
        System.out.println("iki Sayinin Toplami: " + result); 
    }

    public static void main(String args[]) {
        // Sınıfın bir örneğini (objesini) oluşturuyoruz
        ThreadExample1 t1 = new ThreadExample1();
        
        // start() metodunu çağırarak thread'i başlatıyoruz
        // Bu işlem thread'i "Yeni" durumundan "Çalıştırılabilir" durumuna geçirir
        t1.start(); 
    }
}