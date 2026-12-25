# 0203. Remove Linked List Elements

**Difficulty:** Easy  
**Topic:** Linked List  
**Language:** Java  
**LeetCode:** [Remove Linked List Elements](https://leetcode.com/problems/remove-linked-list-elements/)

## 1. Problem Understanding

Given the head of a linked list and an integer `val`, remove all nodes from the linked list that have `Node.val == val`.

Return the new head of the linked list.

## 2. Approach

**Technique: Two-Pointer Approach**

The implementation handles head nodes separately and then traverses the remaining linked list using two pointers.

### Part 1: Remove Matching Head Nodes

- Check whether the head is null.
- If the head value matches the target value, move head to the next node.
- Continue until the head value does not match or the list becomes empty.

### Part 2: Remove Matching Nodes in the Remaining List

Initialize:
- `prev = head`
- `temp = head.next`

Traverse the list:

- If `temp.val == val`, update `prev.next = temp.next` and move temp forward.
- Otherwise, move both prev and temp forward.

Return the updated head.

## 3. Example

**Input:**

```text
head = [6,6,1,2,6,3]
val = 6
```

**Output:**

```text
[1,2,3]
```

## 4. Complexity Analysis

- Time Complexity: O(n)
- Auxiliary Space Complexity: O(1)

Each node is visited at most once, and only two pointers are used.

## 5. Edge Cases

- Empty linked list.
- All nodes contain the target value.
- Head contains the target value.
- Target value appears in the middle.
- No nodes contain the target value.

## 6. Key Learning

- How to delete consecutive matching head nodes.
- How to remove middle nodes by updating references.
- How to use previous and current pointers during traversal.
- How to handle an empty linked list.