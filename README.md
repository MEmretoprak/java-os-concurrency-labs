<div align="center">

# Java OS & Concurrency Labs

### Operating Systems Process Management, Multithreading & Synchronization Implementations in Java

🇬🇧 **English** | [🇹🇷 Türkçe](README.tr.md)

[![Java](https://img.shields.io/badge/Java-Concurrency_%26_OS-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Topic](https://img.shields.io/badge/CS_Fundamentals-Operating_Systems-1e293b?style=for-the-badge)](https://github.com/MEmretoprak/java-os-concurrency-labs)

</div>

---

## Overview

A structured collection of **Operating Systems & Concurrency** laboratory implementations in **Java**, covering OS process spawning, stream redirection, thread creation (`Thread` & `Runnable`), inter-thread coordination (`synchronized`, `wait`/`notify`), critical section protection, and semaphore-based mutual exclusion.

---

## Modules

| Module | Concepts Covered | Source Files |
| :--- | :--- | :--- |
| **`01-process-management`** | Spawning OS processes via `Runtime.exec()`, capturing process stdout, sequential execution with `Process.waitFor()` | `Osprocess.java`, `Processcikti.java`, `Process_waitForMethodExample1.java`, `Process_waitForMethodExample2.java` |
| **`02-multithreading`** | Creating threads via `Thread` subclassing & `Runnable` interface, concurrent numeric calculation across threads | `ThreadExample1.java`, `ThreadExample2.java`, `TestThread1.java` |
| **`03-wait-notify`** | Producer-consumer / worker coordination using `synchronized`, `wait()`, and `notify()` monitors | `ThreadA.java`, `ThreadB.java`, `IsletimSistemleriLab5.java` |
| **`04-critical-section`** | Shared resource contention and critical section synchronization patterns | `KritikBolgeUygulamasi.java` |
| **`05-semaphore-synchronization`** | Controlling concurrent critical-section access with `java.util.concurrent.Semaphore` | `SemaforUygulamasi.java` |

---

## Running an Example

Compile and run any lab using `javac` and `java` (JDK 11+):

```bash
# Example: Semaphore synchronization lab
javac -d out 05-semaphore-synchronization/SemaforUygulamasi.java
java -cp out com.mycompany.semaforuygulamasi.SemaforUygulamasi
```

*(Note: Process management demos in `01-process-management/` invoke Windows utilities such as `cmd.exe`, `mspaint.exe`, and `notepad.exe`.)*
