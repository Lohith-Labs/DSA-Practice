# Linked List Cycle II

**Platform:** LeetCode  
**Problem Number:** 142  
**Difficulty:** Medium  
**Topic:** Linked List, Two Pointers

## Problem Description

Given the head of a linked list, return the node where the cycle begins.

If there is no cycle, return null.

## Approach: Floyd's Cycle Detection Algorithm

We solve this problem in two phases.

### Phase 1: Detect the Cycle

- Initialize slow and fast pointers at the head.
- Move slow by one step and fast by two steps.
- If both pointers meet, a cycle exists.
- If fast reaches null, no cycle exists.

### Phase 2: Find the Starting Node

- Keep slow at the meeting point.
- Move the head pointer to the beginning of the list.
- Move both pointers one step at a time.
- The node where they meet again is the starting point of the cycle.

## Java Solution

```java
public class Solution {
    public ListNode detectCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (fast == slow) {
                while (slow != head) {
                    slow = slow.next;
                    head = head.next;
                }
                return head;
            }
        }

        return null;
    }
}
```

## Example

**Input:**
```text
3 -> 2 -> 0 -> -4
     ^         |
     |_________|
```

**Output:** Node with value 2 (cycle starting node).

## Complexity Analysis

- **Time Complexity:** O(n) — Cycle detection and finding the starting node take linear time.
- **Auxiliary Space Complexity:** O(1) — Only two pointers are used.

## Key Learnings

- Floyd's Cycle Detection Algorithm.
- Finding the cycle starting node.
- Understanding the meeting point of slow and fast pointers.
- Applying the mathematical property of cycle detection.
- Solving the problem without extra data structures.