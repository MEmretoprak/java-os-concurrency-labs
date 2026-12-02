/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.semaforuygulamasi;


import java.util.concurrent.Semaphore; // Semaphore sınıfı için gerekli kütüphane

/**
 * Amaç: Semaphore nesnesi yardımıyla kritik bölge kontrolünü sağlamak.
 * Kazanım: Semaphore sınıfını kullanmayı öğrenmek.
 */
public class SemaforUygulamasi extends Thread { // Sınıf ismini dosya adınla eşitledim
    int id;
    // Aynı anda sadece 1 thread'in girmesine izin veren semafor
    static Semaphore semaphore = new Semaphore(1);

    public SemaforUygulamasi(int id) {
        this.id = id; //
    }

    @Override
    public void run() {
        try {
            // Kritik bölgeye giriş izni istenir
            semaphore.acquire(); 
            
            /* --- Kritik Bölge Başlangıcı --- */
            System.out.println("Kritik bolge: " + getName()); //
            /* --- Kritik Bölge Sonu --- */
            
        } catch (InterruptedException e) {
            // Hata yönetimi
        } finally {
            // İş bittiğinde izin serbest bırakılır
            semaphore.release();
            System.out.println("Thread birakildi: " + getName()); //
        }
    }

    public static void main(String[] args) {
        // İki farklı thread nesnesi oluşturuluyor
        SemaforUygulamasi esim1 = new SemaforUygulamasi(5);
        SemaforUygulamasi esim2 = new SemaforUygulamasi(2);

        // Thread'ler başlatılıyor
        esim1.start(); 
        esim2.start();
    }
}
