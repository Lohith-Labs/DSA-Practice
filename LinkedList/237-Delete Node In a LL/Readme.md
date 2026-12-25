# 0237. Delete Node in a Linked List

**Difficulty:** Medium  
**Topic:** Linked List  
**Language:** Java  
**LeetCode:** [Delete Node in a Linked List](https://leetcode.com/problems/delete-node-in-a-linked-list/)

## 1. Problem Understanding

We are given a reference to a node that needs to be deleted from a singly linked list.

We are not given access to the head or the previous node.

We need to delete the given node without returning anything.

## 2. Approach

**Technique: Copy Next Node's Value and Skip It**

Since we don't have access to the previous node, we cannot directly change the previous node's `next` reference.

Instead:

1. Copy the next node's value into the current node.
2. Update the current node's `next` to skip the next node.

## 3. Code Explanation

```java
node.val = node.next.val;
```

Copies the next node's value into the given node.

```java
node.next = node.next.next;
```

Skips the next node by connecting the current node directly to the node after it.

## 4. Complexity Analysis

- Time Complexity: O(1)
- Auxiliary Space Complexity: O(1)

## 5. Important Edge Case

The given node is guaranteed not to be the tail node.

Therefore, `node.next` will not be null.

The commented-out tail deletion logic is unnecessary because this problem guarantees that the given node is not the last node.

## 6. Key Learning

In a singly linked list, when the previous node is unavailable, we can delete a non-tail node by copying the next node's value and skipping the next node.