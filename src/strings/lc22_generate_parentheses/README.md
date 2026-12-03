# LC22 - Generate Parentheses

## Problem

Given `n` pairs of parentheses, write a function to generate all combinations of well-formed parentheses.

Problem Link: https://leetcode.com/problems/generate-parentheses/

## Approach Used

### Backtracking

**Time Complexity:** O(4ⁿ / √n)

**Space Complexity:** O(n) (recursion call stack, excluding output list)

Build valid parentheses strings recursively by tracking the count of opening (`open`) and closing (`close`) parentheses added so far.

## Algorithm

1. Initialize an empty `result` list.
2. Start backtracking with an empty string `current = ""`, `open = 0`, and `close = 0`.
3. Base case: when `current.length() == 2 * n`, add `current` to `result` and return.
4. If `open < n`, append `'('` and recurse with `open + 1`.
5. If `close < open`, append `')'` and recurse with `close + 1`.
6. Return `result`.

The validity rules at every step are:

```text
1. Add '(' only if open < n
2. Add ')' only if close < open
```

---

## Example

Input:

```text
n = 3
```

Output:

```text
["((()))","(()())","(())()","()(())","()()()"]
```

Explanation:

There are `5` valid combinations of `3` pairs of well-formed parentheses.

---

## Another Example

Input:

```text
n = 1
```

Output:

```text
["()"]
```

---

## Complexity

| Approach | Time Complexity | Space Complexity |
|----------|-----------------|------------------|
| Backtracking | O(4ⁿ / √n) | O(n) |

The number of valid parentheses sequences of length `2n` corresponds to the `n`-th Catalan number.

---

## Notes

By enforcing `open < n` and `close < open` during recursion, invalid prefixes (such as starting with `')'` or exceeding `n` opening brackets) are pruned immediately without needing post-validation.
