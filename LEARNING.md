Day 1 : 12/25/2026

**Your `filter`, which you already wrote and understand:**

```java
static <T> List<T> filter(List<T> in, Predicate<T> p) {
    List<T> out = new ArrayList<>();
    for (T item : in) {
        if (p.test(item)) out.add(item);
    }
    return out;
}
```

It makes an empty list, loops over every item, asks the predicate "keep this one?", and adds the item if the answer is yes. The items stay unchanged and only some are dropped.

## `map`: the same shape as `filter`, with 4 changes

```java
static <T, R> List<R> map(List<T> in, Function<T, R> f) {
    List<R> out = new ArrayList<>();
    for (T item : in) {
        out.add(f.apply(item));
    }
    return out;
}
```

| | `filter` | `map` |
| --- | --- | --- |
| Question asked per item | "Keep it?" (yes/no) | "What should it become?" |
| Passed-in lambda type | `Predicate<T>` | `Function<T, R>` |
| Method called on it | `p.test(item)` | `f.apply(item)` |
| What goes in `out` | the original item, only if yes | the new value, for every item |

**Why two type letters?** `filter` returns the same kind of thing it was given, so one letter `T` is enough. `map` can change the type. In our exercise, Strings go in and Integers come out. So `T` means "what goes in" (String) and `R` means "what comes out" (Integer). Compare this with the `Function<String,Integer> len` you wrote in Exercise 2. It is the same `Function`, now used inside a method.

**Trace of `map(longNames, n -> n.length())`.** `longNames` is `[Robert, Priya]`:

1. `out` starts empty: `[]`
2. `item = "Robert"`, `f.apply("Robert")` gives `6`, so `out = [6]`
3. `item = "Priya"`, `f.apply("Priya")` gives `5`, so `out = [6, 5]`
4. Return `[6, 5]`

## `reduce`: the new idea, a running total

You have done this with a loop many times:

```java
int total = 0;
for (int n : numbers) {
    total = total + n;
}
```

`reduce` is that loop with the two changing parts passed in. The `0` becomes the `identity` argument (the starting value), and the `+` becomes `op`:

```java
static <T> T reduce(List<T> in, T identity, BinaryOperator<T> op) {
    T result = identity;
    for (T item : in) {
        result = op.apply(result, item);
    }
    return result;
}
```

`BinaryOperator<T>` is the one from your calculator in Exercise 5. It takes two values of the same type and returns one, such as `(a, b) -> a + b`.

**Trace of `reduce(lengths, 0, (a, b) -> a + b)`.** `lengths` is `[6, 5]`:

1. `result = 0`
2. `item = 6`: `result = apply(0, 6) = 0 + 6 = 6`
3. `item = 5`: `result = apply(6, 5) = 6 + 5 = 11`
4. Return `11`

## Putting the three together

```java
List<String> names = List.of("Ann", "Robert", "Li", "Priya");

List<String> longNames = filter(names, n -> n.length() > 3);  // [Robert, Priya]
List<Integer> lengths = map(longNames, n -> n.length());      // [6, 5]
int total = reduce(lengths, 0, (a, b) -> a + b);              // 11
```

Each line feeds its result into the next. A stream does exactly this on Day 3, written as one chain: `names.stream().filter(...).map(...).reduce(...)`.

Which part is still unclear: `map`'s two type letters, `reduce`'s running total, or how the three connect? Name one and I'll go deeper on only that.