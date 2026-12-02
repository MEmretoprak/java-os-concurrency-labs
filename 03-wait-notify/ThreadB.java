package com.mycompany.threada; // Paket adı bu olmalı

class ThreadB extends Thread {
    int total;

    @Override
    public void run() {
        synchronized (this) {
            for (int i = 0; i < 100; i++) {
                total += i; // 0'dan 100'e kadar toplama
            }
            notify(); // İşlem bittiğinde haber ver
        }
    }
}