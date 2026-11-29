package com.dojo.leetcode;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

/** 第 1 题 两数之和：哈希表一次遍历。 */
class TwoSumTest {

    @ParameterizedTest
    @CsvSource({
        "'2,7,11,15', 9, '0,1'",
        "'3,2,4', 6, '1,2'",
        "'3,3', 6, '0,1'"
    })
    void 返回两数下标(String numsCsv, int target, String expectedCsv) {
        int[] nums = parse(numsCsv);
        int[] expected = parse(expectedCsv);
        assertArrayEquals(expected, Solutions.twoSum(nums, target));
    }

    static int[] parse(String csv) {
        if (csv.isEmpty()) return new int[0];
        String[] parts = csv.split(",");
        int[] out = new int[parts.length];
        for (int i = 0; i < parts.length; i++) out[i] = Integer.parseInt(parts[i].trim());
        return out;
    }
}
