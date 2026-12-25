# Delete the Middle Node of a Linked List

**Platform:** LeetCode  
**Problem Number:** 2095  
**Difficulty:** Medium  
**Topic:** Linked List, Slow and Fast Pointers

## Problem Description

Given the head of a singly linked list, delete the middle node and return the head of the modified list.

For an even-length list, the second middle node is considered the middle node.

## Approach: Slow & Fast Pointers

We use three pointers:

- `slow` moves one step at a time.
- `fast` moves two steps at a time.
- `temp` stores the previous node of `slow`.

When the fast pointer reaches the end, the slow pointer will be at the middle node.

We delete the middle node by connecting its previous node to its next node.

## Algorithm

1. Handle empty and single-node lists.
2. Initialize `slow`, `fast`, and `temp` at the head.
3. Move `temp` to the previous slow node.
4. Move slow one step forward.
5. Move fast two steps forward.
6. Repeat until fast reaches the end.
7. Skip the middle node using `temp.next = slow.next`.
8. Return the original head.

## Java Solution

```java
class Solution {
    public ListNode deleteMiddle(ListNode head) {
        if (head == null || head.next == null) {
            return null;
        }

        ListNode slow = head;
        ListNode fast = head;
        ListNode temp = head;

        while (fast != null && fast.next != null) {
            temp = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

        temp.next = slow.next;
        return head;
    }
}
```

## Example

**Input:**
```text
1 -> 2 -> 3 -> 4 -> 5
```

**Output:**
```text
1 -> 2 -> 4 -> 5
```

The middle node `3` is deleted.

## Complexity Analysis

- **Time Complexity:** O(n) — The list is traversed once.
- **Auxiliary Space Complexity:** O(1) — Only pointer variables are used.

## Key Learnings

- Slow and Fast Pointer technique.
- Finding the middle node in a single traversal.
- Tracking the previous node using an additional pointer.
- Deleting a node by changing links.
- Handling empty, single-node, and even-length lists.