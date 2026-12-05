package ru.job4j.pools;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.concurrent.ExecutionException;
import java.util.stream.Stream;

class RolColSumTest {

    private static final int[][] MATRIX = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
    };

    @FunctionalInterface
    interface SumFunction {
        RolColSum.Sums[] apply(int[][] matrix) throws ExecutionException, InterruptedException;
    }

    static Stream<Arguments> sumFunctions() {
        return Stream.of(
                Arguments.of("sync", (SumFunction) RolColSum::sum),
                Arguments.of("async", (SumFunction) RolColSum::asyncSum)
        );
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("sumFunctions")
    public void whenSum(String name, SumFunction function) throws ExecutionException, InterruptedException {
        RolColSum.Sums[] sums = function.apply(MATRIX);

        Assertions.assertThat(sums[0].getRowSum()).isEqualTo(6);
        Assertions.assertThat(sums[1].getRowSum()).isEqualTo(15);
        Assertions.assertThat(sums[2].getRowSum()).isEqualTo(24);
        Assertions.assertThat(sums[0].getColSum()).isEqualTo(12);
        Assertions.assertThat(sums[1].getColSum()).isEqualTo(15);
        Assertions.assertThat(sums[2].getColSum()).isEqualTo(18);
    }
}
