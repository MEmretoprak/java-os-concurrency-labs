package isletim.sistemleri.lab5; // Paket adın

/**
 * Thread yönetimi: wait ve notify kullanımı
 * Amaç: Thread fonksiyonları ile üretici-tüketici mantığını anlamak
 */
public class Isletimsistemlerilab5 { // Dosya adınla birebir aynı

    public static void main(String[] args) {
        // Hesaplama yapacak olan thread nesnesini oluşturuyoruz
        VeriIsleyici isci = new VeriIsleyici();
        isci.start(); // Thread'i başlatır ve run() metodunu çalıştırır

        // 'isci' nesnesi üzerinde kilit oluşturarak senkronizasyon sağlıyoruz
        synchronized (isci) {
            try {
                System.out.println("Alt threadin islemini bitirmesini bekle..."); //
                
                // isci thread'i notify() gönderene kadar ana thread burada beklemeye geçer
                isci.wait(); 
                
            } catch (InterruptedException e) {
                e.printStackTrace(); //
            }

            // wait() bittikten sonra hesaplanan toplam sonucu yazdırır
            System.out.println("Hesaplama Bitti. Toplam Deger: " + isci.toplam); 
        }
    }
}

/**
 * Arka planda sayıları toplayan yardımcı thread sınıfı
 */
class VeriIsleyici extends Thread {
    int toplam; // Hesaplanan değer burada tutulur

    @Override
    public void run() {
        // Bu nesne üzerinde işlem yaparken kilitleme yapıyoruz
        synchronized (this) {
            // 0'dan 100'e kadar olan sayıları toplar
            for (int i = 0; i < 100; i++) {
                toplam += i; //
            }
            
            // İşlem bittiğinde wait() durumunda bekleyen ana thread'i uyandırır
            notify(); 
        }
    }
}