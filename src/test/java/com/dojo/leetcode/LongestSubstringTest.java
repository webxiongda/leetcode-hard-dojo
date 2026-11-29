package com.dojo.leetcode;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

/** 第 3 题 无重复字符的最长子串：滑动窗口 + 哈希表。 */
class LongestSubstringTest {

    @ParameterizedTest
    @CsvSource({
        "'abcabcbb', 3",
        "'bbbbb', 1",
        "'pwwkew', 3",
        "'', 0",
        "'dvdf', 3"
    })
    void 返回最长无重复子串长度(String s, int expected) {
        assertEquals(expected, Solutions.lengthOfLongestSubstring(s));
    }
}
