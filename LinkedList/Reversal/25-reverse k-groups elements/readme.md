# LeetCode 25 - Reverse Nodes in k-Group

**Difficulty:** Hard  
**Topic:** Linked List  
**Platform:** LeetCode

## Problem
Given the head of a linked list, reverse the nodes in groups of size `k`.

If the remaining nodes are fewer than `k`, leave them in their original order.

## Approach: Group-wise Iterative Reversal

1. Initialize two pointers, `slow` and `fast`, at the head.
2. Check whether the first group contains `k` nodes.
3. If the group is incomplete, return the original head.
4. Reverse the first complete group using an iterative reverse function.
5. For each remaining group, connect the previous group's tail to the current group.
6. Check whether the current group contains `k` nodes.
7. If the group is incomplete, return the new head without reversing the remaining nodes.
8. Reverse the complete group.
9. Connect the previous group's tail to the new head of the reversed group.
10. Continue until all complete groups are reversed.

## Example

**Input:** `1 → 2 → 3 → 4 → 5`, `k = 2`

**Output:** `2 → 1 → 4 → 3 → 5`

The last node remains unchanged because it does not form a complete group.

## Complexity Analysis

- **Time Complexity:** O(n) - Each node is traversed a constant number of times.
- **Space Complexity:** O(1) - Only pointers are used; the existing nodes are rearranged.

## Key Learning
Reverse linked-list nodes group by group. Always verify that a complete group of `k` nodes exists before reversing it, so incomplete groups remain unchanged.