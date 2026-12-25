# Reverse a Doubly Linked List

**Platform:** GeeksforGeeks (GFG)  
**Topic:** Doubly Linked List  
**Difficulty:** Easy

## Problem Description

Given the head of a doubly linked list, reverse the list and return the new head.

## Approach: Iterative Pointer Reversal

Reverse both `next` and `prev` pointers of every node.

### Algorithm

1. Initialize `pre = null` and `cur = head`.
2. Traverse the list.
3. Store the original next node in `next`.
4. Update `cur.next = pre`.
5. Update `cur.prev = next`.
6. Move `pre` and `cur` forward.
7. Return `pre` as the new head.

## Java Solution

```java
class Solution {
    public Node reverse(Node head) {
        Node pre = null;
        Node cur = head;
        Node next = head;

        while (next != null) {
            next = cur.next;
            cur.next = pre;
            cur.prev = next;
            pre = cur;
            cur = next;
        }

        return pre;
    }
}
```

## Example

**Before:**
```text
NULL <- 1 <-> 2 <-> 3 -> NULL
```

**After:**
```text
NULL <- 3 <-> 2 <-> 1 -> NULL
```

## Complexity Analysis

- **Time Complexity:** O(n)
- **Auxiliary Space Complexity:** O(1)

## Key Learnings

- Reverse both `next` and `prev` pointers.
- Save the original next node before changing pointers.
- The last processed node becomes the new head.