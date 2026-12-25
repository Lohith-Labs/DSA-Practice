# LeetCode 21 - Merge Two Sorted Lists

**Difficulty:** Easy  
**Topic:** Linked List  
**Platform:** LeetCode

## Problem
Given the heads of two sorted linked lists, merge them into one sorted linked list and return its head.

## Approach: Dummy Node + Two Pointers

1. Initialize two pointers for both input lists.
2. Create a dummy node to simplify the construction of the merged list.
3. Use a temporary pointer to track the last node of the merged list.
4. Compare the values of both current nodes.
5. Attach the smaller node to the merged list.
6. Move the corresponding input pointer and the temporary pointer.
7. When one list becomes empty, attach all remaining nodes from the other list.
8. Return `dummy.next`.

## Example

**Input:**

- List 1: `1 → 3 → 5`
- List 2: `2 → 4 → 6`

**Output:** `1 → 2 → 3 → 4 → 5 → 6`

## Complexity Analysis

- **Time Complexity:** O(n + m) - Each node is processed once.
- **Space Complexity:** O(1) - Existing nodes are reused, with only one dummy node created.

## Key Learning
A dummy node simplifies linked-list construction by providing a fixed starting point. Two pointers help merge sorted lists efficiently without creating new nodes for every element.