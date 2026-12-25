# 0206. Reverse Linked List

**Difficulty:** Easy  
**Topic:** Linked List  
**Language:** Java  
**LeetCode:** [Reverse Linked List](https://leetcode.com/problems/reverse-linked-list/)

## 1. Problem Understanding

Given the head of a singly linked list, reverse the linked list and return the reversed list.

## 2. Approach

**Technique: Iterative Approach Using Three Pointers**

We use three pointers:

- `prev` – Stores the previous node.
- `cur` – Points to the current node.
- `next` – Temporarily stores the next node.

### Algorithm

1. Initialize `prev = null`.
2. Initialize `cur = head`.
3. Store the next node using `next = cur.next`.
4. Reverse the current node's link using `cur.next = prev`.
5. Move `prev` to `cur`.
6. Move `cur` to `next`.
7. Repeat until `cur == null`.
8. Return `prev` as the new head.

## 3. Example

**Input:**

```text
1 → 2 → 3 → 4 → 5 → null
```

**Output:**

```text
5 → 4 → 3 → 2 → 1 → null
```

## 4. Complexity Analysis

- Time Complexity: O(n)
- Auxiliary Space Complexity: O(1)

Each node is visited exactly once, and no additional data structure is used.

## 5. Edge Cases

- Empty linked list.
- Single-node linked list.
- Multiple-node linked list.

## 6. Key Learning

- Reversing links instead of swapping node values.
- Understanding three-pointer manipulation.
- Updating the head after reversing a linked list.
- Achieving O(n) time and O(1) auxiliary space.