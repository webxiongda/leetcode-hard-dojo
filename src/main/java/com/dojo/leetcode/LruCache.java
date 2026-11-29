package com.dojo.leetcode;

import java.util.HashMap;
import java.util.Map;

/**
 * 146. LRU 缓存：HashMap + 自实现双向链表。
 * get / put 都是 O(1)：哈希表定位节点，链表维护访问顺序。
 */
public class LruCache {

    private final int capacity;
    private final Map<Integer, Node> map = new HashMap<>();
    private final Node head = new Node(0, 0); // 哨兵：head.next 是最近使用
    private final Node tail = new Node(0, 0); // 哨兵：tail.prev 是最久未用

    public LruCache(int capacity) {
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        Node node = map.get(key);
        if (node == null) return -1;
        moveToFront(node); // 访问即刷新热度
        return node.value;
    }

    public void put(int key, int value) {
        Node node = map.get(key);
        if (node != null) {
            node.value = value;
            moveToFront(node);
            return;
        }
        Node fresh = new Node(key, value);
        map.put(key, fresh);
        addAfterHead(fresh);
        if (map.size() > capacity) {
            Node victim = tail.prev;
            remove(victim);
            map.remove(victim.key);
        }
    }

    public int size() {
        return map.size();
    }

    private void moveToFront(Node node) {
        remove(node);
        addAfterHead(node);
    }

    private void addAfterHead(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private static class Node {
        final int key;
        int value;
        Node prev, next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }
}
