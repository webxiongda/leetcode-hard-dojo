package com.dojo.leetcode;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** 第 72 题 编辑距离（高频 Hard）：二维 DP。 */
class EditDistanceTest {

    @ParameterizedTest
    @CsvSource({
        "'horse', 'ros', 3",
        "'intention', 'execution', 5",
        "'', '', 0",
        "'', 'abc', 3",
        "'abc', '', 3",
        "'abc', 'abc', 0"
    })
    void 返回最小编辑距离(String word1, String word2, int expected) {
        assertEquals(expected, Solutions.minDistance(word1, word2));
    }
}
