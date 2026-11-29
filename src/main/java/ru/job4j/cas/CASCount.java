package ru.job4j.cas;

import net.jcip.annotations.ThreadSafe;

import java.util.concurrent.atomic.AtomicInteger;

@ThreadSafe
public class CASCount {
    private final AtomicInteger count = new AtomicInteger();

    public void increment() {
        int old;
        int increment;
        do {
            old = count.get();
            increment = old + 1;
        } while (!count.compareAndSet(old, increment));
    }

    public int get() {
        return count.get();
    }
}
