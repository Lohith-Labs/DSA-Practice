# LeetCode 2130 - Maximum Twin Sum of a Linked List

**Difficulty:** Medium  
**Topic:** Linked List  
**Platform:** LeetCode

## Problem
Given a linked list of even length, calculate the twin sum of each pair of nodes and return the maximum twin sum.

The first node and last node form a pair, the second node and second-last node form another pair, and so on.

## Approach: Find Middle + Reverse + Two Pointers

### Step 1: Find the Middle
- Use slow and fast pointers.
- Move slow one step and fast two steps.
- For an even-length list, slow reaches the beginning of the second half.

### Step 2: Reverse the Second Half
- Reverse the second half using an iterative reverse function.
- This makes it possible to compare twin nodes directly.

### Step 3: Calculate Twin Sums
- Initialize one pointer at the original head.
- Initialize another pointer at the reversed second half.
- Calculate the sum of corresponding nodes.
- Update the maximum sum.
- Continue until the reversed second half is completely traversed.

## Example

**Input:** `5 → 4 → 2 → 1`

**Twin Sums:**
- 5 + 1 = 6
- 4 + 2 = 6

**Output:** `6`

## Complexity Analysis

- **Time Complexity:** O(n) - Finding the middle, reversing the second half, and calculating twin sums require linear time.
- **Space Complexity:** O(1) - Only pointers are used, and existing nodes are rearranged.

## Key Learning
For twin-sum problems, reversing the second half allows corresponding nodes to be compared using two pointers in constant extra space.