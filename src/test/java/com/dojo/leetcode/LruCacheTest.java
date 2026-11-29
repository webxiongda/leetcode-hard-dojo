package com.dojo.leetcode;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/** 第 146 题 LRU 缓存（高频 Hard）：HashMap + 双向链表，O(1) get/put。 */
class LruCacheTest {

    @Test
    void 标准LRU淘汰序列() {
        LruCache cache = new LruCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        assertEquals(1, cache.get(1));
        cache.put(3, 3);       // 淘汰 key 2
        assertEquals(-1, cache.get(2));
        cache.put(4, 4);       // 淘汰 key 1
        assertEquals(-1, cache.get(1));
        assertEquals(3, cache.get(3));
        assertEquals(4, cache.get(4));
    }

    @Test
    void get会刷新热度() {
        LruCache cache = new LruCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        cache.get(1);          // key 1 变为最近使用
        cache.put(3, 3);       // 应淘汰 key 2 而非 key 1
        assertEquals(1, cache.get(1));
        assertEquals(-1, cache.get(2));
    }

    @Test
    void 更新已存在key不改变容量() {
        LruCache cache = new LruCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        cache.put(1, 10);      // 更新，不算新增
        assertEquals(10, cache.get(1));
        cache.put(3, 3);       // 淘汰 key 2
        assertEquals(2, cache.size());
    }
}
