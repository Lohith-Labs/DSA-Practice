# Linked List Cycle

**Platform:** LeetCode  
**Problem Number:** 141  
**Difficulty:** Easy  
**Topic:** Linked List, Two Pointers

## Problem Description

Given the head of a linked list, determine if the linked list has a cycle.

A cycle exists if a node can be reached again by continuously following the `next` pointer.

## Approach: Floyd's Cycle Detection Algorithm

Use two pointers:

- Slow pointer moves one step at a time.
- Fast pointer moves two steps at a time.

If a cycle exists, both pointers will eventually meet at the same node.

If the fast pointer reaches null, the linked list does not contain a cycle.

## Java Solution

```java
public class Solution {
    public boolean hasCycle(ListNode head) {
        if (head == null || head.next == null) {
            return false;
        }

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;

            if (slow == fast) {
                return true;
            }
        }

        return false;
    }
}
```

## Example

**Input:**
```text
1 -> 2 -> 3 -> 4
          ↑    |
          |____|
```

**Output:**
```text
true
```

## Complexity Analysis

- **Time Complexity:** O(n) — The two pointers traverse the linked list until they meet or reach the end.
- **Auxiliary Space Complexity:** O(1) — Only two pointers are used.

## Key Learnings

- Floyd's Cycle Detection Algorithm.
- Slow and Fast Pointer technique.
- Reference comparison using `==`.
- Detecting cycles without using extra data structures.