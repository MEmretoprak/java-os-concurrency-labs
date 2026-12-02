package com.mycompany.processcikti;

public class Process_waitForMethodExample2 {
    public static void main(String[] args) {
        try {
            System.out.println("Ms Paint calisacak.");
            Process p1 = Runtime.getRuntime().exec("mspaint.exe"); 
            p1.waitFor(); // Paint kapanana kadar bekle
            
            System.out.println("Ms-paint uygulamasindan ciktiniz."); 
            System.out.println("Notepad calisacak."); 
            Process p2 = Runtime.getRuntime().exec("notepad.exe"); 
            p2.waitFor(); // Notepad kapanana kadar bekle
            
            System.out.println("Notepad uygulamasindan ciktiniz."); 
        } catch (Exception ex) {
            System.out.println("Oops! bir hata olustu."); 
        }
    }
}