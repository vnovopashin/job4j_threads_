package ru.job4j.cas;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CASCountTest {
    @Test
    public void when4IncrementThen4Get() throws InterruptedException {
        CASCount count = new CASCount();
        Thread th = new Thread(() -> {
            count.increment();
            count.increment();
        });

        Thread th2 = new Thread(() -> {
            count.increment();
            count.increment();
        });
        th.start();
        th2.start();
        th.join();
        th2.join();
        assertEquals(4, count.get());
    }
}
