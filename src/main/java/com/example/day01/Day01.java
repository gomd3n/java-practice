package com.example.day01;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.*;

public class Day01 {

    /*
     filter method for exercise 6
     */
    static <T> List<T> filter (List<T> in, Predicate<T> p){
        List<T> out = new ArrayList<>();
        for (T item : in){
            if (p.test(item)) out.add(item);
        }
        return out;
    }
    /*
    Functional Interface for exercise 8
     */
    @FunctionalInterface
    interface TriFunction<A,B,C,R>{
        R apply(A a,B b,C c);
    }

    /*
    Two generic methods for harder follow-up exercise
     */
    static <T,R> List<R> map(List<T> in, Function<T,R> f){
        List<R> mapOut = new ArrayList<>();
        for (T item : in){
            mapOut.add(f.apply(item));
        }
        return mapOut;
    }

    static <T> T reduce(List<T> in, T identity, BinaryOperator<T> op){
        T result = identity;
        for(T item : in){
            result = op.apply(result, item);
        }
        return result;
    }


    public static void main(String[] args) {
        System.out.println("Java is working");
    /*
        Exercise 1. Predict, then run (5 minutes).
        Before running, write down what you think the two lines print:
     */
        System.out.println("Answer 1 : ");
        Predicate<String> isLong = s -> s.length() > 5;
        System.out.println(isLong.test("lambda"));
        System.out.println(isLong.test("java"));

        //Ans 1 : true

       /*
       Exercise 2. Function (10 minutes). Write a Function<Integer,Integer> called doubleIt that doubles a number, and call it with 21.
       Then write a Function<String,Integer> called len using the method reference String::length and call it with "lambda".
        */
        System.out.println("Answer 2 : ");
        Function<Integer,Integer> doubleIt = n -> n*2;
        System.out.println(doubleIt.apply(21));

        Function<String,Integer> len = String::length;
        System.out.println(len.apply("lambda"));

        /*
        Exercise 3. Supplier and Consumer (10 minutes).
        Write a Supplier<String> that returns "hello" and a Consumer<String> that prints its input in upper case.
        Connect them: feed the supplier's value to the consumer.
         */
        System.out.println("Answer 3 : ");
        Supplier<String> hello = ()->"hello";
        Consumer<String> output = s -> System.out.println(s.toUpperCase());
        output.accept(hello.get());

        /*
        Exercise 4. Predicate combinators (10 minutes). Write Predicate<Integer> isEven.
        Then create isOdd from it without writing a new condition, and test both with 4.
         */
        System.out.println("Answer 4 : ");
        Predicate<Integer> isEven = n->n%2==0;
        Predicate<Integer> isOdd = isEven.negate();
        System.out.println(isEven.test(7));
        System.out.println(isOdd.test(2));


        /*
        Exercise 5. A tiny calculator (15 minutes). Build a Map<String, BinaryOperator<Integer>> with the keys "+", "-" and "*", each mapped to a lambda.
        Look up an operator by its symbol and apply it to 6 and 3.
         */
        System.out.println("Exercise 5 : ");
        Map<String, BinaryOperator<Integer>> ops = Map.of(
                "+",(a,b)->a+b,
                "-",(a,b)->a-b,
                "*",(a,b)->a*b);
        System.out.println(ops.get("+").apply(5,4));
        System.out.println(ops.get("*").apply(2,4));



        /*
        Exercise 6. Write your own filter (15 minutes). Write a static method filter that takes a List<T> and a Predicate<T> and returns a new list with only the items that pass.
        Use a plain for loop, no streams.
        Test it with the names Ann, Robert, Li, Priya and a predicate for names longer than 3 characters.
         */
        System.out.println("Exercise 6 : ");
        List<String> names = List.of("Ann", "Robert", "Li", "Priya");
        System.out.println(filter(names,n->n.length()>3));

        /*
        andThen and compose (10 minutes).
        Given plus1 = x -> x + 1 and times2 = x -> x * 2, predict the results of plus1.andThen(times2).apply(5) and plus1.compose(times2).apply(5).
        Then run them.
         */
        System.out.println("Exercise 7 : ");
        Function<Integer, Integer> plus1 = x->x+1;
        Function<Integer, Integer> times2 = x->x*2;
        System.out.println(plus1.andThen(times2).apply(5));
        System.out.println(plus1.compose(times2).apply(5));

        /*
        Exercise 8. Effectively final (10 minutes). Write the code below and read the compiler error.
        Then fix it so it counts the items.
         */
        System.out.println("Exercise 8 : ");
        AtomicInteger count = new AtomicInteger();
        List.of("a", "b", "c").forEach(s -> count.getAndIncrement());
        System.out.println(count.get());
        /*
        Exercise 9. Your own functional interface (10 minutes). Define a TriFunction<A,B,C,R> with one method that takes three inputs and returns a result.
        Use it to add three integers.
         */
        System.out.println("Exercise 9 :");
        TriFunction<Integer,Integer, Integer,Integer> addIntegers = (a,b,c)->a+b+c;
        System.out.println(addIntegers.apply(1,2,3));
        /*
        Exercise 10. Sorting with a lambda (15 minutes). Start with new ArrayList<>(List.of("pear", "fig", "banana", "kiwi")).
        Sort it by length using words.sort(...) with a lambda, print it, then sort it again by length and alphabetically for ties, and print that.
         */
        System.out.println("Exercise 10 : ");
        List<String> words = new ArrayList<>(List.of("pear","fig","banana","kiwi"));
        words.sort((a,b)->Integer.compare(a.length(),b.length()));
        System.out.println(words);

        words.sort(Comparator.comparing(String::length).thenComparing(Comparator.naturalOrder()));
        System.out.println(words);

        /*
        Harder follow-up exercise
        Write two generic methods in the style of your filter: static <T,R> List<R> map(List<T> in, Function<T,R> f) and static <T> T reduce(List<T> in, T identity, BinaryOperator<T> op).
        Don't use streams. Then chain them on the names Ann, Robert, Li, Priya: keep names longer than 3 characters with your filter, map them to their lengths, and reduce with addition.
        You should get 11. This is how a stream pipeline works underneath
         */
        List<String> names1 = List.of("Ann", "Robert", "Li", "Priya");
        List<String> longNames = filter(names,n->n.length()>3);
        List<Integer> lengths = map(longNames, String::length);
        int total = reduce(lengths, 0, Integer::sum);

        System.out.println(longNames);
        System.out.println(lengths);
        System.out.println(total);

    }
}