package ru.job4j.pool;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ParallelSearchIndexTest {
    @Test
    public void whenLessThanTen() {
        Integer[] arr = new Integer[]{5, 4, 3, 1, 2};
        Integer res = ParallelSearchIndex.search(arr, 3);
        assertThat(res).isEqualTo(2);
    }

    @Test
    public void whenMoreThanTen() {
        Integer[] arr = new Integer[]{5, 4, 3, 1, 2, 6, 8, 9, 7, 10, 11, 12, 99};
        Integer res = ParallelSearchIndex.search(arr, 9);
        assertThat(res).isEqualTo(7);
    }

    @Test
    public void whenString() {
        String[] arr = new String[]{"5", "4", "3", "1", "2", "6", "8", "9", "7", "10", "11", "12", "99"};
        Integer res = ParallelSearchIndex.search(arr, "9");
        assertThat(res).isEqualTo(7);
    }

    @Test
    public void whenNotFound() {
        Integer[] arr = new Integer[]{5, 4, 3, 1, 2, 6, 8, 9, 7, 10, 11, 12};
        Integer res = ParallelSearchIndex.search(arr, 99);
        assertThat(res).isEqualTo(-1);
    }

    @Test
    void findsElementInArrayOfExactlyTenThenLinearSearch() {
        Integer[] arr = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};

        assertThat(ParallelSearchIndex.search(arr, 9)).isEqualTo(9);
    }

    @Test
    void findsElementInArrayOfElevenThenRecursiveSearch() {
        Integer[] arr = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        assertThat(ParallelSearchIndex.search(arr, 10)).isEqualTo(10);
    }

    @Test
    void returnsMinusOneWhenElementNotFoundInSmallArray() {
        Integer[] arr = {1, 2, 3};

        assertThat(ParallelSearchIndex.search(arr, 99)).isEqualTo(-1);
    }

    @Test
    void returnsMinusOneWhenElementNotFoundInLargeArray() {
        Integer[] arr = new Integer[100];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i;
        }

        assertThat(ParallelSearchIndex.search(arr, -1)).isEqualTo(-1);
    }

    @Test
    void findsDoubleInLargeArray() {
        Double[] arr = new Double[100];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i + 0.5;
        }

        assertThat(ParallelSearchIndex.search(arr, 42.5)).isEqualTo(42);
    }

    @Test
    void handlesNullElement() {
        String[] arr = {"a", null, "b"};

        assertThat(ParallelSearchIndex.search(arr, null)).isEqualTo(1);
    }
}
