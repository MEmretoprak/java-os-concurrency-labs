package com.mycompany.processcikti;

public class Process_waitForMethodExample1 {
    public static void main(String[] args) {
        try {
            // 1. Yeni bir process (Paint) oluşturur
            System.out.println("Ms Paint programi calistir.");
            Process p = Runtime.getRuntime().exec("mspaint.exe"); 

            // 2. Sen Paint'i kapatana kadar Java programını burada bekletir
            p.waitFor(); 

            // 3. Paint manuel olarak kapatıldığında bu satır çalışır
            System.out.println("Ms paint programindan ciktiniz."); 
            
        } catch (Exception ex) {
            System.out.println("Hata olustu: " + ex); 
        }
    }
}