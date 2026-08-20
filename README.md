# 💱 Crypto Exchange Engine (Advanced Concurrency)

A high-throughput, thread-safe trading engine simulation built with Core Java. This project demonstrates advanced concurrency control, thread pooling, and atomic operations mimicking a real-world financial exchange.

## 🚀 Key Technologies & Concepts
- **Concurrency & Multithreading:** Managed thread lifecycle using `ExecutorService` and `Executors.newFixedThreadPool`.
- **Thread Safety:** Enforced atomic state updates using `java.util.concurrent.locks.ReentrantLock`.
- **Lock-Free Counters:** Utilized `AtomicInteger` for high-performance transaction metric tracking.
- **Load Testing:** Built-in simulation processing 10,000+ concurrent transactions across multiple accounts to measure execution latency (ms).

## ⚙️ Core Features
- Strict balance management preventing race conditions during concurrent deposits/withdrawals.
- Deadlock prevention and safe shutdown hooks.
- Clean code architecture with zero dependencies.

## 💻 Local Setup
```bash
# Clone the repository
git clone [https://github.com/bardaktalper/CryptoExchange.git](https://github.com/bardaktalper/CryptoExchange.git)

# Navigate to directory and compile/run via your IDE