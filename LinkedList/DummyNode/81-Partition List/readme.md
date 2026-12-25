# LeetCode 86 - Partition List

**Difficulty:** Medium  
**Topic:** Linked List  
**Platform:** LeetCode

## Problem
Given the head of a linked list and a value `x`, partition it so that all nodes with values less than `x` come before nodes with values greater than or equal to `x`.

The original relative order of nodes in each partition must be preserved.

## Approach: Two Dummy Nodes + Two Tail Pointers

1. Create two dummy nodes to represent two separate lists.
2. Use `temp1` and `temp2` as tail pointers for both lists.
3. Traverse the original linked list using `temp`.
4. If the current node value is less than `x`, attach it to the first list.
5. Otherwise, attach it to the second list.
6. Move the corresponding tail pointer after attaching each node.
7. Set the last node of the second list to null to avoid unwanted connections.
8. Connect the first list to the second list.
9. Return `dummy1.next`.

## Example

**Input:** `1 → 4 → 3 → 2 → 5 → 2`, `x = 3`

**Output:** `1 → 2 → 2 → 4 → 3 → 5`

## Complexity Analysis

- **Time Complexity:** O(n) - Each node is visited exactly once.
- **Space Complexity:** O(1) - Only two dummy nodes and a constant number of pointers are used. Existing nodes are reused.

## Key Learning
Two dummy nodes can be used to divide a linked list into two separate partitions while maintaining the original relative order. Finally, connect both partitions to form the result.