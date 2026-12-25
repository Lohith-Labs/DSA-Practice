# Middle of the Linked List

**Platform:** LeetCode  
**Problem Number:** 876  
**Difficulty:** Easy  
**Topic:** Linked List, Two Pointers

## Problem Description

Given the head of a singly linked list, return the middle node.

If there are two middle nodes, return the second middle node.

## Approach: Slow and Fast Pointer

Use two pointers:

- Slow pointer moves one step at a time.
- Fast pointer moves two steps at a time.

When the fast pointer reaches the end, the slow pointer will be at the middle node.

## Java Solution

```java
class Solution {
    public ListNode middleNode(ListNode head) {
        ListNode i = head;
        ListNode j = head;

        while (j != null && j.next != null) {
            i = i.next;
            j = j.next.next;
        }

        return i;
    }
}
```

## Example

**Input:**
```text
1 -> 2 -> 3 -> 4 -> 5 -> null
```

**Output:**
```text
3 -> 4 -> 5 -> null
```

## Complexity Analysis

- **Time Complexity:** O(n) — Fast pointer traverses the list.
- **Auxiliary Space Complexity:** O(1) — Only two pointers are used.

## Key Learnings

- Slow and Fast Pointer technique.
- Finding the middle node in a single traversal.
- Handling odd and even length linked lists.
- For even-length lists, this approach returns the second middle node.