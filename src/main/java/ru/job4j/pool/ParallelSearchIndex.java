package ru.job4j.pool;

import java.util.Objects;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

public class ParallelSearchIndex<T> extends RecursiveTask<Integer> {
    private static final int THRESHOLD = 10;

    private final T[] array;
    private final T target;
    private final int start;
    private final int end;

    public ParallelSearchIndex(T[] array, int start, int end, T target) {
        this.array = array;
        this.target = target;
        this.start = start;
        this.end = end;
    }

    @Override
    protected Integer compute() {
        if (end - start < THRESHOLD) {
            return linearSearch();
        }

        int mid = start + (end - start) / 2;

        ParallelSearchIndex<T> leftSearch =
                new ParallelSearchIndex<>(array, start, mid, target);
        ParallelSearchIndex<T> rightSearch =
                new ParallelSearchIndex<>(array, mid + 1, end, target);

        rightSearch.fork();
        int left = leftSearch.compute();
        int right = rightSearch.join();

        return left != -1 ? left : right;
    }

    private int linearSearch() {
        for (int i = start; i <= end; i++) {
            if (Objects.equals(array[i], target)) {
                return i;
            }
        }
        return -1;
    }

    public static <T> int search(T[] array, T target) {
        if (array == null || array.length == 0) {
            return -1;
        }

        return new ForkJoinPool().invoke(
                new ParallelSearchIndex<>(array, 0, array.length - 1, target)
        );
    }
}
