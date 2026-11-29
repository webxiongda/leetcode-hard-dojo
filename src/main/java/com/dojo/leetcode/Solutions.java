package com.dojo.leetcode;

import java.util.HashMap;
import java.util.Map;

/**
 * Hot 100 核心套路的参考答案。
 * 每个方法对应一类高频题型，练习时先自己写，再看这里对比。
 */
public final class Solutions {

    private Solutions() {}

    /** 1. 两数之和：用 HashMap 把 O(n^2) 降到 O(n)。 */
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            Integer j = seen.get(target - nums[i]);
            if (j != null) return new int[]{j, i};
            seen.put(nums[i], i);
        }
        return new int[0];
    }

    /** 3. 无重复字符最长子串：滑动窗口，右指针扩展、左指针收缩。 */
    public static int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> lastSeen = new HashMap<>();
        int left = 0, best = 0;
        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            // 左指针只前进不后退，避免重复扫描
            if (lastSeen.containsKey(c)) left = Math.max(left, lastSeen.get(c) + 1);
            lastSeen.put(c, right);
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    /** 42. 接雨水：双指针夹逼，按较小边界计算水量。 */
    public static int trap(int[] height) {
        if (height == null || height.length < 3) return 0;
        int left = 0, right = height.length - 1, water = 0;
        int leftMax = 0, rightMax = 0;
        while (left < right) {
            if (height[left] < height[right]) {
                leftMax = Math.max(leftMax, height[left]);
                water += leftMax - height[left];
                left++;
            } else {
                rightMax = Math.max(rightMax, height[right]);
                water += rightMax - height[right];
                right--;
            }
        }
        return water;
    }

    /** 72. 编辑距离：二维 DP，dp[i][j] = 把 word1 前 i 个转成 word2 前 j 个的最小操作数。 */
    public static int minDistance(String word1, String word2) {
        int m = word1.length(), n = word2.length();
        int[][] dp = new int[m + 1][n + 1];
        for (int i = 0; i <= m; i++) dp[i][0] = i;
        for (int j = 0; j <= n; j++) dp[0][j] = j;
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1];
                } else {
                    dp[i][j] = 1 + Math.min(dp[i - 1][j], Math.min(dp[i][j - 1], dp[i - 1][j - 1]));
                }
            }
        }
        return dp[m][n];
    }
}
