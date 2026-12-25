# LeetCode 19 - Remove Nth Node From End of List

**Difficulty:** Medium  
**Topic:** Linked List  
**Platform:** LeetCode

## Problem
Given the head of a linked list, remove the nth node from the end of the list and return its head.

## Approach: Two Pointer Technique

1. Initialize `slow` and `fast` at the head.
2. Move `fast` forward by `n` nodes.
3. If `fast` becomes null, the head node must be removed. Return `head.next`.
4. Move both pointers one step at a time until `fast.next` becomes null.
5. Now `slow` points to the node just before the target node.
6. Skip the target node using `slow.next = slow.next.next`.
7. Return the head.

## Example

**Input:** `1 → 2 → 3 → 4 → 5`, `n = 2`

**Output:** `1 → 2 → 3 → 5`

The second node from the end (node 4) is removed.

## Complexity Analysis

- **Time Complexity:** O(n) - The linked list is traversed in a single pass.
- **Space Complexity:** O(1) - Only two pointers are used.

## Key Learning
Moving the fast pointer `n` steps ahead creates a gap of `n` nodes between the two pointers. When fast reaches the last node, slow reaches the node just before the target node.