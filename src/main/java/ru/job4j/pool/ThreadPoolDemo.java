package ru.job4j.pool;

public class ThreadPoolDemo {
    public static void main(String[] args) throws InterruptedException {
        ThreadPool threadPool = new ThreadPool();
        for (int i = 0; i < 4; i++) {
            Runnable job = new Job("Job-" + i);
            try {
                threadPool.work(job);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        threadPool.shutdown();
    }
}
