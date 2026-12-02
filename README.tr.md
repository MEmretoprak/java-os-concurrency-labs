<div align="center">

# Java İşletim Sistemleri & Eşzamanlılık Labları

### Java ile Süreç Yönetimi, Çoklu İş Parçacığı (Multithreading) ve Senkronizasyon Uygulamaları

[🇬🇧 English](README.md) | 🇹🇷 **Türkçe**

[![Java](https://img.shields.io/badge/Java-E%C5%9Fzamanl%C4%B1l%C4%B1k_%26_OS-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Konu](https://img.shields.io/badge/CS_Temelleri-%C4%B0%C5%9Fletim_Sistemleri-1e293b?style=for-the-badge)](https://github.com/MEmretoprak/java-os-concurrency-labs)

</div>

---

## Proje Özeti

Bu repo, **İşletim Sistemleri ve Eşzamanlılık (Concurrency)** laboratuvarlarında **Java** ile geliştirilmiş uygulamaların düzenli bir koleksiyonudur. İşletim sistemi süreç yönetimi, standart çıktı okuma, `Thread` / `Runnable` ile çoklu iş parçacığı oluşturma, `synchronized` / `wait` / `notify` koordinasyonu, kritik bölge kontrolü ve `Semaphore` tabanlı senkronizasyon konularını kapsar.

---

## Modüller

| Modül | İşlenen Kavramlar | Kaynak Dosyalar |
| :--- | :--- | :--- |
| **`01-process-management`** | `Runtime.exec()` ile dış süreç başlatma, süreç çıktısı okuma ve `Process.waitFor()` ile sıralı yürütme | `Osprocess.java`, `Processcikti.java`, `Process_waitForMethodExample1.java`, `Process_waitForMethodExample2.java` |
| **`02-multithreading`** | `Thread` kalıtımı ve `Runnable` arayüzü ile iş parçacığı oluşturma, paralel hesaplama | `ThreadExample1.java`, `ThreadExample2.java`, `TestThread1.java` |
| **`03-wait-notify`** | `synchronized`, `wait()` ve `notify()` kullanarak üretici-tüketici ve iş parçacığı koordinasyonu | `ThreadA.java`, `ThreadB.java`, `IsletimSistemleriLab5.java` |
| **`04-critical-section`** | Paylaşılan kaynak erişimi ve kritik bölge (Critical Section) senkronizasyonu | `KritikBolgeUygulamasi.java` |
| **`05-semaphore-synchronization`** | `java.util.concurrent.Semaphore` ile eşzamanlı kritik bölge kontrolü | `SemaforUygulamasi.java` |

---

## Çalıştırma Örneği

Herhangi bir örneği `javac` ve `java` (JDK 11+) ile derleyip çalıştırabilirsiniz:

```bash
# Örnek: Semafor senkronizasyon uygulaması
javac -d out 05-semaphore-synchronization/SemaforUygulamasi.java
java -cp out com.mycompany.semaforuygulamasi.SemaforUygulamasi
```

*(Not: `01-process-management/` altındaki bazı süreç örnekleri `cmd.exe`, `mspaint.exe` ve `notepad.exe` gibi Windows araçlarını çağırır.)*
