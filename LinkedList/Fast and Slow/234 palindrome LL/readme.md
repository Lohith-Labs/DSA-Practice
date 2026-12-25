# Palindrome Linked List

**Platform:** LeetCode  
**Problem Number:** 234  
**Difficulty:** Easy  
**Topic:** Linked List, Two Pointers

## Problem Description

Given the head of a singly linked list, determine whether the linked list is a palindrome.

A palindrome reads the same forward and backward.

## Approach: Slow & Fast Pointer + Reverse Linked List

We solve this problem in three steps:

### Step 1: Find the Middle

- Initialize slow and fast pointers at the head.
- Move slow by one step and fast by two steps.
- When fast reaches the end, slow points to the middle.

### Step 2: Reverse the Second Half

- Start reversing the list from the middle node.
- Use three pointers: `prev`, `cur`, and `next`.
- After reversing, `prev` points to the head of the reversed second half.

### Step 3: Compare Both Halves

- Start one pointer from the original head.
- Start another pointer from the reversed second half.
- Compare their values.
- If any values differ, return false.
- If all values match, return true.

## Java Solution

```java
class Solution {
    public boolean isPalindrome(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // Find the middle node
        // Reverse the second half
        ListNode prev = null;
        ListNode cur = slow;
        ListNode next = slow;

        while (cur != null) {
            next = next.next;
            cur.next = prev;
            prev = cur;
            cur = next;
        }

        // Compare both halves
        ListNode temp = head;

        while (prev != null) {
            if (temp.val != prev.val) {
                return false;
            }

            temp = temp.next;
            prev = prev.next;
        }

        return true;
    }
}
```

## Example

**Input:**
```text
1 -> 2 -> 2 -> 1 -> null
```

**Output:**
```text
true
```

**Input:**
```text
1 -> 2 -> 3 -> null
```

**Output:**
```text
false
```

## Complexity Analysis

- **Time Complexity:** O(n) — Finding the middle, reversing the second half, and comparing take linear time.
- **Auxiliary Space Complexity:** O(1) — Only pointer variables are used.

## Key Learnings

- Slow and Fast Pointer technique.
- Finding the middle of a linked list.
- Reversing a linked list in-place.
- Comparing two linked list halves.
- Combining multiple linked list techniques to solve a problem.

## Important Note

This solution modifies the original linked list by reversing its second half. If the original list must be preserved, reverse the second half again after comparison.