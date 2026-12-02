package com.mycompany.testthread1;

// Ortalama hesaplayan Thread sınıfı
class ortalama extends Thread {
    String[] a;
    double toplam = 0;

    public ortalama(String[] k) {
        this.a = k;
    }

    @Override
    public void run() {
        for (int i = 0; i < a.length; i++) {
            toplam += Double.parseDouble(a[i]);
        }
        double sonuc = toplam / a.length;
        System.out.println("ortalama = " + sonuc);
    }
}

// Minimum değeri bulan Thread sınıfı
class min extends Thread {
    String[] a;
    public min(String[] k) { this.a = k; }

    @Override
    public void run() {
        double minimum = Double.parseDouble(a[0]);
        for (int i = 1; i < a.length; i++) {
            if (Double.parseDouble(a[i]) < minimum) {
                minimum = Double.parseDouble(a[i]);
            }
        }
        System.out.println("min = " + minimum);
    }
}

// Maksimum değeri bulan Thread sınıfı
class max extends Thread {
    String[] a;
    public max(String[] k) { this.a = k; }

    @Override
    public void run() {
        double maximum = Double.parseDouble(a[0]);
        for (int i = 1; i < a.length; i++) {
            if (Double.parseDouble(a[i]) > maximum) {
                maximum = Double.parseDouble(a[i]);
            }
        }
        System.out.println("max = " + maximum);
    }
}

// ANA PROGRAM SINIFI - Dosya adı TestThread1.java olmalı
public class TestThread1 {
    public static void main(String[] args) throws InterruptedException {
        if (args.length == 0) {
            System.out.println("Lutfen parametre (sayi) giriniz!");
            return;
        }

        // Thread nesnelerini oluşturma
        ortalama x1 = new ortalama(args);
        min x2 = new min(args);
        max x3 = new max(args);

        // Threadleri başlatma
        x1.start();
        x2.start();
        x3.start();
    }
}
