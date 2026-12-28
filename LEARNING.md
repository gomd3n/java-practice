## Quick rules
- "For each X, a Y" in the question → **Map**. Plain collection in, plain collection out → **List**.
- Counting → `merge(key, 1, Integer::sum)`. Grouping → `computeIfAbsent(key, k -> new ArrayList<>()).add(item)`.
- Use TreeMap when you want sorted keys in the output. HashMap has no guaranteed order.
- Strings sort alphabetically, not by urgency. Use a rank (or an enum) for priority.
- If a lambda only calls one existing method, use a method reference. If it does more (`n -> n * 2`), keep the lambda.
- `List.of(...)` can't be changed. Wrap it in `new ArrayList<>(...)` if you need `removeIf` or `replaceAll`.

## Day 1: Lambdas and functional interfaces
- A functional interface has exactly one abstract method (`Predicate`, `Function`, `BinaryOperator`, `Comparator`). A lambda can be used wherever one is expected.
- Passing behavior as an argument: I wrote my own generic `filter`, `map` and `reduce`, which is what streams do on Day 3.
- `reduce` needs an identity (starting value): `0` for sums, `1` for products.
- A local variable used inside a lambda must be effectively final. Use `AtomicInteger` when a counter has to change.
- Redo: type `filter`, `map` and `reduce` from scratch, then predict the output of changed lambdas before running them.
- My mistakes (from the Day 1 review):
    - `doubleIt` used `n -> n * n`, which squares. Doubling is `n -> n * 2` (21 gives 42, not 441).
    - Exercise 4 tested the wrong inputs (`isEven(7)`, `isOdd(2)`). The task said to test both predicates with 4, which would have shown `true` and `false` and proved the negate works.
    - Exercise 5 used 5,4 and 2,4 and never used `"-"`. The task said to apply the operators to 6 and 3 and look up each symbol (expected 9, 3 and 18).
    - Wrote `s -> s.length()` where the task wanted the method reference `String::length`.
    - Pattern: I got the code to run but didn't check my output against the exact values in the exercise text. Before moving on, re-read the task and compare the printed output to the expected line.

## Day 2: Method references, comparators, Map and List helpers
- Four kinds of method reference: static (`Integer::parseInt`), bound to one object (`System.out::println`), on each item's own type (`String::toLowerCase`), constructor (`ArrayList::new`).
- Sorting: `Comparator.comparing` for text, `comparingInt` for ints (avoids boxing). Chain with `thenComparing`, flip with `reversed()`.
- Map helpers: `merge` for counts, `computeIfAbsent` for groups. List helpers: `removeIf` (delete matches), `replaceAll` (change in place).
- A method that takes a `Comparator` lets the caller choose the order. This is the same idea as passing behavior on Day 1.
- My mistakes:
    - Used the Exercise 6 map pattern in Exercise 7, where a plain list was needed.
    - Wrote method references as bare statements. They need a target type, such as `Function<String,String> f = String::toLowerCase;`.
    - Left unused auto-imports in the file.
    - Didn't prove in Exercise 8 that the original list was unchanged.
- Redo: Exercises 1, 3 and 7, then the "Triage board" follow-up.