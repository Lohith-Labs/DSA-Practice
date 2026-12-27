# LeetCode 83 - Remove Duplicates from Sorted List

**Difficulty:** Easy  
**Topic:** Linked List  
**Platform:** LeetCode

## Problem
Given the head of a sorted linked list, delete all duplicate values so that each element appears only once.

Return the sorted linked list.

## Approach: Single Pointer

1. Initialize a pointer `temp` at the head.
2. Traverse while `temp` and `temp.next` are not null.
3. If both nodes have the same value, skip the next node using `temp.next = temp.next.next`.
4. Otherwise, move `temp` to the next node.
5. Return the original head.

## Example

**Input:** `1 → 1 → 2 → 3 → 3`

**Output:** `1 → 2 → 3`

## Complexity Analysis

- **Time Complexity:** O(n) - Each node is visited at most once.
- **Space Complexity:** O(1) - Only one pointer is used.

## Key Learning
In a sorted linked list, duplicate values are always adjacent. We can remove duplicates by comparing the current node with its next node and adjusting pointers.