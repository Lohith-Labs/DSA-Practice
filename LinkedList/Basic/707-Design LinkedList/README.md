# 0707. Design Linked List

**Difficulty:** Medium  
**Topic:** Linked List  
**Language:** Java  
**LeetCode:** [Design Linked List](https://leetcode.com/problems/design-linked-list/)

## 1. Problem Understanding

Design a singly linked list that supports the following operations:

- `get(index)` – Return the value at the given index. If invalid, return -1.
- `addAtHead(val)` – Insert a node at the beginning.
- `addAtTail(val)` – Insert a node at the end.
- `addAtIndex(index, val)` – Insert a node at the specified index.
- `deleteAtIndex(index)` – Delete the node at the specified index.

## 2. Data Structure Used

**Singly Linked List**

Each node contains:
- `data` – Stores the node value.
- `next` – Stores the reference to the next node.

The `head` pointer stores the address of the first node.

## 3. Approach

Implemented a singly linked list using a custom Node class.

Used a `head` pointer to access the first node and a temporary pointer (`temp`) to traverse the list.

### Operations

**1. Get(index)**
- Check whether the index is valid.
- Traverse the list using a temporary pointer.
- Return the value when the required index is reached.
- Return -1 if the index is invalid.

**2. Add At Head**
- Create a new node.
- Point its `next` to the current head.
- Update head to the new node.

**3. Add At Tail**
- Create a new node.
- Traverse until the last node.
- Connect the last node to the new node.

**4. Add At Index**
- Handle index 0 separately by updating head.
- Traverse to the node before the required index.
- Connect the new node to the next node.
- Update the previous node's next pointer.

**5. Delete At Index**
- Handle index 0 separately by updating head.
- Traverse to the node before the target node.
- Skip the target node by updating the previous node's next pointer.

## 4. Complexity Analysis

| Operation | Time Complexity |
|---|---|
| get(index) | O(n) |
| addAtHead(val) | O(1) |
| addAtTail(val) | O(n) |
| addAtIndex(index, val) | O(n) |
| deleteAtIndex(index) | O(n) |

**Space Complexity:** O(1) auxiliary space per operation.

The linked list itself requires O(n) space to store n nodes.

## 5. Key Learnings

- How to create a custom Node class.
- How to connect nodes using references.
- How to traverse a singly linked list.
- How to insert nodes at different positions.
- How to delete nodes by changing references.
- How to handle edge cases such as an empty list and head deletion.

## 6. Implementation

Refer to [Solution.java](Solution.java) for the complete Java implementation.