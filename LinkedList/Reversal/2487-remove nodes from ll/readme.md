# LeetCode 2487 - Remove Nodes From Linked List

**Difficulty:** Medium  
**Topic:** Linked List  
**Platform:** LeetCode

## Problem
Given the head of a linked list, remove every node that has a node with a strictly greater value anywhere to its right.

Return the head of the modified linked list.

## Approach: Reverse + Remove Smaller Nodes + Reverse Back

### Step 1: Reverse the Linked List
- Reverse the original linked list.
- This changes the original right-side nodes into left-side nodes.

### Step 2: Remove Smaller Nodes
- Traverse the reversed list.
- Compare the current node with its next node.
- If the current value is greater than the next value, skip the next node.
- Otherwise, move to the next node.
- Continue until the list is traversed.

### Step 3: Reverse Back
- Reverse the modified list again.
- Return the new head in the original order.

## Example

**Input:** `5 → 2 → 13 → 3 → 8`

**Output:** `13 → 8`

Nodes 5, 2, and 3 are removed because they have strictly greater values to their right.

## Complexity Analysis

- **Time Complexity:** O(n) - The list is reversed, traversed, and reversed again.
- **Space Complexity:** O(1) - Only pointers are used; existing nodes are rearranged.

## Key Learning
Reversing a linked list can simplify problems involving comparisons with nodes on the right side. It allows us to process those nodes from left to right without using an extra data structure.