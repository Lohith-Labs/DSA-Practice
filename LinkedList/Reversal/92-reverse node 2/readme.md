# LeetCode 92 - Reverse Linked List II

**Difficulty:** Medium  
**Topic:** Linked List  
**Platform:** LeetCode

## Problem
Given the head of a singly linked list and two positions `left` and `right`, reverse the nodes from position `left` to position `right` and return the modified list.

## Approach: Boundary Tracking + Iterative Reversal

1. Initialize a pointer at the head.
2. Traverse until the `left` position and track the previous node using `link`.
3. Find the node at the `right` position using another pointer.
4. Initialize `prev` to the node after the right boundary.
5. Start reversing from the left node for `right - left + 1` nodes.
6. After reversal, `prev` points to the new beginning of the reversed sublist.
7. If `link` is null, the reversed sublist starts at the head. Return `prev`.
8. Otherwise, connect `link.next` to `prev` and return the original head.

## Example

**Input:** `1 → 2 → 3 → 4 → 5`, `left = 2`, `right = 4`

**Output:** `1 → 4 → 3 → 2 → 5`

## Complexity Analysis

- **Time Complexity:** O(n) - Traversing to the boundaries and reversing the sublist.
- **Space Complexity:** O(1) - Only pointers are used.

## Key Learning
To reverse a sublist without losing the remaining nodes, initialize `prev` to the node after the right boundary. After reversal, reconnect the reversed sublist to the node before the left boundary.