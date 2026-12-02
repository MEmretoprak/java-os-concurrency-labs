package com.mycompany.processcikti;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class Processcikti {
    public static void main(String[] args) throws IOException {
        // Windows komut satırı üzerinde 'dir' komutunu çalıştırır
        Runtime rt = Runtime.getRuntime();
        Process dirProc = rt.exec("cmd /C dir");
        
        // Process'in çıktısını almak için InputStream kullanılır
        InputStream in = dirProc.getInputStream();
        
        // Gelen veriyi okuyup konsola yazdırma işlemi
        try (BufferedReader br = new BufferedReader(new InputStreamReader(in))) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        }
    }
}