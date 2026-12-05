package ru.job4j.pools;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.concurrent.ExecutionException;

class RolColSumTest {
    @Test
    public void whenSumSync() {
        RolColSum.Sums[] rolColSum = RolColSum.sum(new int[][]{
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        });
        Assertions.assertThat(rolColSum[0].getRowSum()).isEqualTo(6);
        Assertions.assertThat(rolColSum[1].getRowSum()).isEqualTo(15);
        Assertions.assertThat(rolColSum[2].getRowSum()).isEqualTo(24);
        Assertions.assertThat(rolColSum[0].getColSum()).isEqualTo(12);
        Assertions.assertThat(rolColSum[1].getColSum()).isEqualTo(15);
        Assertions.assertThat(rolColSum[2].getColSum()).isEqualTo(18);
    }

    @Test
    public void whenSumAsync() throws ExecutionException, InterruptedException {
        RolColSum.Sums[] rolColSum = RolColSum.asyncSum(new int[][]{
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        });
        Thread.sleep(1);
        Assertions.assertThat(rolColSum[0].getRowSum()).isEqualTo(6);
        Assertions.assertThat(rolColSum[1].getRowSum()).isEqualTo(15);
        Assertions.assertThat(rolColSum[2].getRowSum()).isEqualTo(24);
        Assertions.assertThat(rolColSum[0].getColSum()).isEqualTo(12);
        Assertions.assertThat(rolColSum[1].getColSum()).isEqualTo(15);
        Assertions.assertThat(rolColSum[2].getColSum()).isEqualTo(18);
    }
}
