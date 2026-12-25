# Odd Even Linked List

**Platform:** LeetCode  
**Problem Number:** 328  
**Difficulty:** Medium  
**Topic:** Linked List

## Problem Description

Given the head of a singly linked list, group all nodes at odd indices together followed by nodes at even indices.

The relative order of nodes within the odd and even groups must be maintained.

**Note:** Odd and even refer to node positions, not node values.

## Approach: Two Pointer Chain Rearrangement

We maintain two separate chains using odd and even pointers.

- `odd` points to the current odd-position node.
- `even` points to the current even-position node.
- `evenhead` stores the beginning of the even chain.

### Algorithm

1. Handle empty and single-node lists.
2. Initialize odd pointer at head and even pointer at head.next.
3. Store the even chain's starting node in `evenhead`.
4. Connect the current odd node to the next odd node.
5. Move the odd pointer forward.
6. Connect the current even node to the next even node.
7. Move the even pointer forward.
8. Repeat until no more odd-even pairs remain.
9. Attach the even chain after the odd chain.
10. Return the original head.

## Java Solution

```java
class Solution {
    public ListNode oddEvenList(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }

        ListNode odd = head;
        ListNode even = head.next;
        ListNode evenhead = even;

        while (even != null && even.next != null) {
            odd.next = even.next;
            odd = odd.next;

            even.next = odd.next;
            even = even.next;
        }

        odd.next = evenhead;
        return head;
    }
}
```

## Example

**Input:**
```text
1 -> 2 -> 3 -> 4 -> 5
```

**Output:**
```text
1 -> 3 -> 5 -> 2 -> 4
```

## Complexity Analysis

- **Time Complexity:** O(n) — Each node is traversed at most once.
- **Auxiliary Space Complexity:** O(1) — Only pointers are used; existing nodes are rearranged.

## Key Learnings

- Grouping linked list nodes by their positions.
- Maintaining two separate chains using pointers.
- Preserving the relative order of nodes.
- Connecting two chains without creating extra nodes.
- Using pointer rearrangement to achieve constant extra space.