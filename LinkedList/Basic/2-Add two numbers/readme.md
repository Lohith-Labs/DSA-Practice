# 0002. Add Two Numbers

**Difficulty:** Medium  
**Topic:** Linked List, Math  
**Language:** Java  
**LeetCode:** [Add Two Numbers](https://leetcode.com/problems/add-two-numbers/)

## 1. Problem Understanding

You are given two non-empty linked lists representing two non-negative integers.

The digits are stored in reverse order, and each node contains a single digit.

Add the two numbers and return the sum as a linked list.

## 2. Approach

**Technique: Carry-Based Addition with Two Pointers**

Use two pointers to traverse both linked lists simultaneously.

Maintain a carry variable to handle sums greater than 9.

Create a new linked list to store the result using head and tail pointers.

### Algorithm

1. Initialize two temporary pointers for both input lists.
2. Initialize carry = 0.
3. Traverse both lists while both pointers are not null.
4. Calculate the digit using `(val1 + val2 + carry) % 10`.
5. Update carry using `(val1 + val2 + carry) / 10`.
6. Add the calculated digit to the result linked list.
7. Traverse any remaining nodes in the first list.
8. Traverse any remaining nodes in the second list.
9. If carry is greater than zero, add it to the result.
10. Return the result head.

## 3. Example

**Input:**

```text
l1 = [2,4,3]
l2 = [5,6,4]
```

**Calculation:**

342 + 465 = 807

**Output:**

```text
[7,0,8]
```

## 4. Result Linked List Creation

Use two pointers:

- `head` – Points to the first node of the result.
- `tail` – Points to the last node of the result.

The `add()` method creates a new node and attaches it to the tail.

This allows inserting result digits in O(1) time per insertion.

## 5. Complexity Analysis

Let n and m be the lengths of the two linked lists.

- Time Complexity: O(max(n, m))
- Auxiliary Space Complexity: O(1), excluding the output linked list.
- Output Space Complexity: O(max(n, m) + 1)

## 6. Edge Cases

- Both lists contain only one digit.
- Different lengths of linked lists.
- Carry generated during addition.
- Final carry remaining after traversal.

## 7. Key Learning

- Adding numbers represented by linked lists.
- Understanding reverse-order digit representation.
- Handling carry during addition.
- Traversing two linked lists simultaneously.
- Constructing a result linked list using head and tail pointers.