/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.kritikbolgeuygulamasi;



/**
 * Sakarya Uygulamalı Bilimler Üniversitesi - İşletim Sistemleri Laboratuvarı
 * Konu: Kritik Bölge (Critical Section) Uygulaması
 */
public class KritikBolgeUygulamasi {
    public final static int NUMTHREADS = 3; // Toplam thread sayısı
    public static int sharedData = 0;       // Paylaşılan veri
    public static int sharedData2 = 0;      // Paylaşılan veri 2

    // Kritik bölgeyi yönetmek için kilit nesnesi
    static class theLock extends Object {}
    static public theLock lockObject1 = new theLock();

    static class theThread extends Thread {
        @Override
        public void run() {
            // Thread'in çalıştığını belirt
            System.out.print("Thread " + getName() + ": Girdi\n");
            
            // synchronized bloğu ile kritik bölgeyi koruma altına al
            synchronized (lockObject1) {
                // Kritik Bölge Başlangıcı
                System.out.print("Thread " + getName() + ": Kritik bolge basla, senkron blok tutuldu\n");
                
                ++sharedData;  // Veri artırımı
                --sharedData2; // Veri azaltımı
                
                System.out.print("Thread " + getName() + ": Kritik bolge bitir, senkron blogu birak\n");
                // Kritik Bölge Sonu
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        theThread threads[] = new theThread[NUMTHREADS]; //
        System.out.print("Test islemine gir\n"); //
        
        // Main thread, lockObject1'i tutarak thread'leri bekletir
        synchronized (lockObject1) {
            System.out.print("Thread olustur\n"); //
            for (int i = 0; i < NUMTHREADS; ++i) {
                threads[i] = new theThread(); //
                threads[i].start();           //
            }
            
            System.out.print("Paylasilan veri isi icin bekle\n"); //
            try {
                // 3 saniye boyunca kilidi elinde tutar
                Thread.sleep(3000); 
            } catch (InterruptedException e) {
                System.out.print("bekleme bitti\n"); //
            }
            // Bu blok bittiğinde kilit serbest kalır
        }

        System.out.print("Threadleri isinin bitmesi icin bekle\n"); //
        for (int i = 0; i < NUMTHREADS; ++i) {
            threads[i].join(); // Threadlerin işini bitirmesini bekle
        }
        System.out.println("Tum islemler basariyla tamamlandi.");
    }
}