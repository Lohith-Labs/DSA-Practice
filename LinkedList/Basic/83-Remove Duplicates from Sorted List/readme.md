# LeetCode 83 - Remove Duplicates from Sorted List

**Difficulty:** Easy  
**Topic:** Linked List  
**Platform:** LeetCode

## Problem
Given the head of a sorted linked list, remove all duplicate values so that each element appears only once.

Return the linked list.

## Approach: Two-Pointer Technique (Single Traversal)

1. Initialize `temp` at the head.
2. Traverse while `temp` and `temp.next` are not null.
3. If `temp.val == temp.next.val`, skip the next node using `temp.next = temp.next.next`.
4. Otherwise, move `temp` to the next node.
5. Return the head.

Since the list is sorted, duplicate elements are always adjacent.

## Example

**Input:** `1 → 1 → 2 → 3 → 3`

**Output:** `1 → 2 → 3`

## Complexity Analysis

- **Time Complexity:** O(n) - Each node is visited at most once.
- **Space Complexity:** O(1) - Only a pointer is used.

## Key Learning
In a sorted linked list, adjacent duplicate nodes can be removed by changing the `next` pointer without creating a new linked list.