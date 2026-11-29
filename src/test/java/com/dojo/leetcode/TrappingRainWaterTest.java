package com.dojo.leetcode;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** 第 42 题 接雨水（高频 Hard）：双指针，左右夹逼。 */
class TrappingRainWaterTest {

    @ParameterizedTest
    @CsvSource({
        "'0,1,0,2,1,0,1,3,2,1,2,1', 6",
        "'4,2,0,3,2,5', 9",
        "'1,1,1', 0",
        "'', 0"
    })
    void 返回接水量(String heightCsv, int expected) {
        int[] height = TwoSumTest.parse(heightCsv);
        assertEquals(expected, Solutions.trap(height));
    }
}
