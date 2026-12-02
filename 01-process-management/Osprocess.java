package com.mycompany.osprocess;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;

public class Osprocess {

    public static void main(String[] args) throws IOException {
        // Parametre kontrolü: cmd.exe /C ping gibi 3 parametre gelmeli
        if (args.length < 3) {
            System.err.println("Kullanim: java OSProcess <komut> <parametre1> <parametre2>");
            System.exit(0);
        }

        try {
            // 1. Kısım: ProcessBuilder ile komutu çalıştır (Örn: ping)
            ProcessBuilder pb = new ProcessBuilder(args[0], args[1], args[2], "www.subu.edu.tr");
            Process process = pb.start();

            // Çıktıyı oku ve ekrana yazdır
            InputStream is = process.getInputStream();
            BufferedReader br = new BufferedReader(new InputStreamReader(is));
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
            br.close();

            // 2. Kısım: Runtime.exec ile alternatif çalıştırma (Örn: dir)
            String[] commandLine = {args[0], args[1], "dir"};
            Process process2 = Runtime.getRuntime().exec(commandLine);
            System.out.println("Process 2 PID: " + process2.pid()); // PID yazdır

            // 3. Kısım: İnternet bağlantısını kontrol et
            eris();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void eris() {
        try {
            URL url = new URL("https://www.subu.edu.tr/");
            URLConnection conn = url.openConnection();
            conn.connect(); // SUBÜ sitesine bağlanmayı dene
            System.out.println("Baglanti basarili"); // Başarılıysa yazdır
        } catch (Exception e) {
            System.out.println("Baglanti basarisiz");
        }
    }
}
