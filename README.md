# LeetCode 高频题道场 · 五题打通四类套路

> 主线二：把大厂社招前两轮的「一票否决线」练成肌肉记忆。不追求题量，追求**一类题一套路**，用三遍法把每道题变成面试时能边写边讲的条件反射。
>
> 收录的 5 道题覆盖哈希、双指针、滑动窗口、DP、链表五类最高频题型，共 21 个参数化验收用例。

## 为什么只收五题

```mermaid
flowchart LR
    A[两数之和<br/>哈希] --> B[最长子串<br/>滑动窗口]
    B --> C[接雨水<br/>双指针]
    C --> D[编辑距离<br/>二维DP]
    D --> E[LRU缓存<br/>哈希表+链表]
```

这五道题分别代表一类题型的**最优解范式**。吃透一道，同类的十道都能迁移。面试考的是套路识别 + 复杂度分析，不是背答案。

## 题目与套路

| 题号 | 题目 | 难度 | 核心套路 | 时间复杂度 | 一句话思路 |
|---|---|---|---|---|---|
| 1 | 两数之和 | Easy | 哈希表一次遍历 | O(n) | 边遍历边查 `target - nums[i]` 是否见过 |
| 3 | 无重复字符最长子串 | Medium | 滑动窗口 | O(n) | 右指针扩展、左指针记录上次出现位置收缩 |
| 42 | 接雨水 | Hard | 双指针夹逼 | O(n) | 按较小的边界计算水量，左右往中间逼近 |
| 72 | 编辑距离 | Hard | 二维 DP | O(mn) | `dp[i][j]` = 前 i 个字符转成前 j 个字符的最小操作数 |
| 146 | LRU 缓存 | Medium | HashMap + 双向链表 | O(1) | 哈希表定位节点，链表维护访问热度 |

## 实现要点（对答案时重点看）

### 双指针为什么能算接雨水

```java
if (height[left] < height[right]) {
    leftMax = Math.max(leftMax, height[left]);
    water += leftMax - height[left];  // 左侧边界较矮，水量由它决定
    left++;
} else {
    rightMax = Math.max(rightMax, height[right]);
    water += rightMax - height[right];
    right--;
}
```

关键洞察：水量由**较矮的一侧**决定。当 `height[left] < height[right]` 时，`leftMax` 一定不超过 `rightMax`，所以可以放心用 `leftMax` 计算，无需知道右侧的精确最大值。这是从 O(n) 空间降到 O(1) 的核心。

### 滑动窗口的左指针只前进不后退

```java
if (lastSeen.containsKey(c)) left = Math.max(left, lastSeen.get(c) + 1);
```

用 `Math.max` 而非直接赋值，是为了防止左指针回退（比如 `abba` 这种重复字符场景）。这个细节是这题最容易写错的地方。

### LRU 的 O(1) 从哪来

```java
// 哨兵 head.next 是最近使用，tail.prev 是最久未用
private void moveToFront(Node node) {
    remove(node);
    addAfterHead(node);
}
```

`get` 和 `put` 都用哈希表 O(1) 定位，再用双向链表 O(1) 移动节点。淘汰时删 `tail.prev` 即可。单链表做不到 O(1) 删除指定节点，这是必须用双向链表的原因。

## 怎么练（三遍法）

```text
第一遍 · 建立套路
  读测试 → 合上 Solutions.java 自己写 → mvn test 看红变绿

第二遍 · 限时盲写
  15 分钟/题，不看任何提示，一次写对

第三遍 · 口述模拟
  边写边讲：暴力解 → 优化思路 → 复杂度 → 极端用例
```

| 遍次 | 时间盒 | 通过标准 |
|---|---|---|
| 第一遍 | 每题思考 ≤ 20 分钟，卡壳才看答案 | 能独立写出该题模板 |
| 第二遍 | 15 分钟/题 | 无 Bug、边界完整 |
| 第三遍 | 边写边讲 | 暴力→优化→复杂度→极端用例全讲清 |

**验收标准不是「写出来」，而是「讲得清」。** 面试管用的是你能解释为什么这么优化。

## 验收

```bash
mvn test
# Tests run: 21, Failures: 0, Errors: 0, Skipped: 0
```

21 个用例覆盖：正常输入、空输入、单元素、全相等、边界值、容量淘汰等。

## 扩展建议（真正检验学会没有）

按学习路线图的专题顺序，每题练完后**自己新加一条 `@CsvSource` 边界用例**：

- 两数之和：无解时返回空数组
- 最长子串：空字符串、全相同字符
- 接雨水：少于 3 个柱子、全递增/全递减
- 编辑距离：空串、完全相同的串
- LRU：容量为 1、重复 put 同一 key

能写出覆盖边界的用例，才说明真正理解了题目约束，而不只是背了实现。

## 仓库结构

```text
leetcode-hard-dojo/
├── pom.xml                          # Java 21 + JUnit 5 参数化
├── src/main/java/com/dojo/leetcode/
│   ├── Solutions.java               # 四道算法题参考答案
│   └── LruCache.java                # LRU 缓存参考实现
└── src/test/java/com/dojo/leetcode/ # 21 个参数化验收用例
```

## License

MIT
