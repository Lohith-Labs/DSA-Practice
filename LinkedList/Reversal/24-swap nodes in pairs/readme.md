# LeetCode 24 - Swap Nodes in Pairs

**Difficulty:** Medium  
**Topic:** Linked List  
**Platform:** LeetCode

## Problem
Given a linked list, swap every two adjacent nodes and return its head.

Node values must not be modified. Only the links between nodes should be changed.

## Approach: Dummy Node + Pointer Manipulation

1. Create a dummy node pointing to the original head.
2. Initialize `temp1` at the dummy node and `curr` at the head.
3. Continue while `curr` and `curr.next` are not null.
4. Connect `temp1.next` to the second node of the current pair.
5. Connect the first node to the node after the pair.
6. Connect the second node to the first node.
7. Move `curr` to the next pair.
8. Move `temp1` to the end of the swapped pair.
9. Return `dummy.next`.

## Example

**Input:** `1 → 2 → 3 → 4`

**Output:** `2 → 1 → 4 → 3`

## Complexity Analysis

- **Time Complexity:** O(n) - Each pair is processed once.
- **Space Complexity:** O(1) - Only a dummy node and pointers are used.

## Key Learning
Swapping linked-list nodes requires carefully updating their next pointers. A dummy node simplifies handling the first pair because the new head may change.