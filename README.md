# Longest Valid Parentheses (Java)

Solution for finding the length of the longest valid (well-formed) parentheses substring.

## Approach
Uses a monotonic index stack initialized with `-1` as a base index:
- Push the index of every `'('`.
- Pop on every `')'`. If the stack becomes empty, push the current index as the new base; otherwise, compute `current_index - stack.peek()`.

## Complexity
- **Time Complexity:** O(n) — single pass through the string.
- **Space Complexity:** O(n) — worst-case stack storage.

## How to Run
```bash
javac LongestValidParentheses.java
java LongestValidParentheses