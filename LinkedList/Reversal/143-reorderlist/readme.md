# LeetCode 143 - Reorder List

**Difficulty:** Medium  
**Topic:** Linked List  
**Platform:** LeetCode

## Problem
Given a singly linked list:

`L0 → L1 → L2 → ... → Ln`

Reorder it into:

`L0 → Ln → L1 → Ln-1 → L2 → Ln-2 → ...`

The node values must not be modified. Only the links should be rearranged.

## Approach: Find Middle + Reverse + Merge

### Step 1: Find the Middle
- Use slow and fast pointers to find the middle node.
- Track the previous node using `prev`.
- Disconnect the first half using `prev.next = null`.

### Step 2: Reverse the Second Half
- Call the reverse function on the second half.
- The second half will now be in reverse order.

### Step 3: Alternating Merge
- Start with the first half and reversed second half.
- Connect one node from the second half, followed by one node from the first half.
- Continue until one list is exhausted.
- Attach any remaining nodes.

## Example

**Input:** `1 → 2 → 3 → 4 → 5`

**Output:** `1 → 5 → 2 → 4 → 3`

## Complexity Analysis

- **Time Complexity:** O(n) - Finding the middle, reversing, and merging take linear time.
- **Space Complexity:** O(1) - Only pointers are used, and the existing nodes are rearranged.

## Key Learning
Reordering a linked list can be achieved efficiently by splitting it into two halves, reversing the second half, and merging both halves alternately.