# LeetCode 82 - Remove Duplicates from Sorted List II

**Difficulty:** Medium  
**Topic:** Linked List  
**Platform:** LeetCode

## Problem
Given the head of a sorted linked list, delete all nodes that have duplicate numbers, leaving only distinct numbers from the original list.

## Approach: Dummy Node + Two Pointers

1. Create a dummy node to maintain the result list.
2. Use `temp` to track the last node in the result list.
3. Traverse the original list using `head`.
4. If the current node and next node have equal values:
   - Skip all nodes belonging to that duplicate group.
   - Move `head` to the next distinct value.
5. Otherwise:
   - Attach the current node to the result list.
   - Move both pointers forward.
6. Set `temp.next = null` to terminate the result list.
7. Return `dummy.next`.

## Example

**Input:** `1 → 2 → 3 → 3 → 4 → 4 → 5`

**Output:** `1 → 2 → 5`

All occurrences of duplicate values are removed.

## Complexity Analysis

- **Time Complexity:** O(n) - Every node is traversed at most once.
- **Space Complexity:** O(1) - Only a constant number of pointers are used.

## Key Learning
LeetCode 82 requires removing all occurrences of duplicate values, unlike LeetCode 83, which keeps one occurrence. A dummy node helps construct the result list easily.