# LeetCode 148 - Sort List

**Difficulty:** Medium  
**Topic:** Linked List, Merge Sort  
**Platform:** LeetCode

## Problem
Given the head of a linked list, return the list after sorting it in ascending order.

## Approach: Merge Sort

Merge Sort follows three main steps:

### 1. Divide
- Use slow and fast pointers to find the middle of the linked list.
- Use `prev.next = null` to split the list into two halves.

### 2. Recursively Sort
- Call `sortList()` on the left half.
- Call `sortList()` on the right half.
- Continue dividing until each sublist contains only one node.

### 3. Merge
- Compare the first nodes of both sorted lists.
- Attach the smaller node to the result list.
- Move the corresponding pointer forward.
- Attach the remaining nodes after one list becomes empty.

## Example

**Input:** `4 → 2 → 1 → 3`

**Output:** `1 → 2 → 3 → 4`

## Complexity Analysis

- **Time Complexity:** O(n log n) - The list is divided into log n levels, and merging each level takes O(n) time.
- **Space Complexity:** O(log n) - Recursive function calls use stack space.

## Key Learning
Merge Sort is an efficient sorting algorithm for linked lists because it does not require random access to elements. Slow and fast pointers help divide the list, while merging combines sorted halves.