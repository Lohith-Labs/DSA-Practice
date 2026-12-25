# LeetCode 160 - Intersection of Two Linked Lists

**Difficulty:** Easy  
**Topic:** Linked List  
**Platform:** LeetCode

## Problem
Given the heads of two singly linked lists, find the node at which the two lists intersect.

Return the actual intersection node. If the lists do not intersect, return null.

## Approach: Two Pointer (Path Switching)

1. Initialize `temp1` at `headA` and `temp2` at `headB`.
2. Traverse both lists simultaneously.
3. When `temp1` reaches null, redirect it to `headB`.
4. When `temp2` reaches null, redirect it to `headA`.
5. Continue until both pointers point to the same node.
6. Return that node.

Both pointers travel the same total distance:

- Pointer 1: Length of A + Length of B
- Pointer 2: Length of B + Length of A

Therefore, they meet at the intersection node. If there is no intersection, both eventually become null.

## Example

**List A:** `4 → 1 → 8 → 4 → 5`

**List B:** `5 → 6 → 1 → 8 → 4 → 5`

**Output:** Intersection node with value `8` (assuming both lists share the same actual nodes from node 8 onward).

## Complexity Analysis

- **Time Complexity:** O(m + n)
- **Space Complexity:** O(1)

## Key Learning
Two pointers can solve linked-list intersection problems without calculating the lengths of the lists. Switching the pointers to the opposite lists balances the distance travelled.