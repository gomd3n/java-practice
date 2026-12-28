package com.example.day02;

import com.sun.source.tree.Tree;

import javax.print.DocFlavor;
import java.util.*;

public class Day02 {

    static List<Ticket> sampleTickets() {
        return new ArrayList<>(List.of(
                new Ticket(1, "Password reset failing", "OPEN", "HIGH", "alice", 50),
                new Ticket(2, "Printer offline", "CLOSED", "LOW", "bob", 5),
                new Ticket(3, "Portal form error", "OPEN", "MEDIUM", "alice", 30),
                new Ticket(4, "Request stuck in approval", "OPEN", "HIGH", "carol", 80),
                new Ticket(5, "Wi-Fi drops in lab", "OPEN", "LOW", "bob", 12),
                new Ticket(6, "Report shows old data", "CLOSED", "MEDIUM", "carol", 20)));
    }

    static <T> void printSorted(List<T> items, Comparator<T> order) {
        List<T> copy = new ArrayList<>(items);
        copy.sort(order);
        copy.forEach(System.out::println);
    }

    public static void main(String[] args) {
//        List<Ticket> tickets = sampleTickets();
//        tickets.forEach(System.out::println);

//        //Sort by hours open, smallest first:
//        List<Ticket> tickets = sampleTickets();
//        tickets.sort(Comparator.comparingInt(Ticket::getHoursOpen));
//        tickets.forEach(System.out::println);

//        //Sort by urgency first, then by hours open with the oldest first:
//        List<Ticket> tickets = sampleTickets();
//        tickets.sort(Comparator.comparingInt(Ticket::priorityRank)
//                .thenComparing(Comparator.comparingInt(Ticket::getHoursOpen).reversed()));
//        tickets.forEach(System.out::println);

//        //Now a trap. Sort by the priority text itself:
//        List<Ticket> tickets = sampleTickets();
//        tickets.sort(Comparator.comparing(Ticket::getPriority));
//        tickets.forEach(System.out::println);

//        //Helpers on Map and List
//        // merge: count words. If the key is missing store 1, otherwise add 1 to the old value.
//        Map<String, Integer> counts = new TreeMap<>();
//        for (String word : "to be or not to be".split(" ")) {
//            counts.merge(word, 1, Integer::sum);
//        }
//        System.out.println(counts);
//
//// computeIfAbsent: group tickets by assignee. Create the list the first time a name appears.
//        Map<String, List<Ticket>> byAssignee = new TreeMap<>();
//        for (Ticket t : sampleTickets()) {
//            byAssignee.computeIfAbsent(t.getAssignee(), name -> new ArrayList<>()).add(t);
//        }
//        byAssignee.forEach((name, list) -> System.out.println(name + " -> " + list.size() + " tickets"));
//
//// removeIf: delete every item that matches a condition.
//        List<Ticket> open = sampleTickets();
//        open.removeIf(t -> t.getStatus().equals("CLOSED"));
//        System.out.println(open.size());
//
//// replaceAll: change every item in place.
//        List<String> names = new ArrayList<>(List.of("ann", "bob", "cy"));
//        names.replaceAll(String::toUpperCase);
//        System.out.println(names);

//       /* Exercise 1. Method references (5 minutes). Rewrite each lambda as a method reference, and say which of the four kinds it is.
//        1.  s -> s.toLowerCase()
//        2.  text -> Integer.parseInt(text)
//        3.  () -> new ArrayList<String>()
//        4.  x -> System.out.println(x)
//        5.  (a, b) -> Integer.compare(a, b)
//        */
//        //Answer 1:
////        String::toLowerCase;
////        Integer::parseInt;
////        ArrayList::new;
////        System.out::println;
////        Integer::compare;

//        /*
//        Exercise 2. Sort by title (5 minutes). Print the tickets sorted alphabetically by title.
//        The ids should come out as 1, 3, 2, 6, 4, 5.
//         */
//        List<Ticket> tickets = sampleTickets();
//        tickets.sort(Comparator.comparing(Ticket::getTitle));
//        tickets.forEach(System.out::println);

//        /*
//        Exercise 3. Two sort rules (5 minutes). Sort by assignee name, and for the same assignee show the ticket open the longest first.
//        The ids should come out as 1, 3, 5, 2, 4, 6.
//         */
//        List<Ticket> tickets = sampleTickets();
//        tickets.sort(Comparator.comparing(Ticket::getAssignee)
//                .thenComparing(Comparator.comparing(Ticket::getHoursOpen).reversed()));
//        tickets.forEach(System.out::println);

//        /*
//        Exercise 4. Word frequency (5 minutes). Count the words in "the cat and the hat and the bat" using merge, and print the map.
//        Expected: {and=2, bat=1, cat=1, hat=1, the=3}
//         */
//        Map<String, Integer> counts = new TreeMap<>();
//        for (String word : "the cat and the hat and the bat".split(" ")){
//            counts.merge(word, 1, Integer::sum);
//        }
//        System.out.println(counts);

//        /*
//        Exercise 5. Group by first letter (5 minutes). Given List.of("apple", "avocado", "banana", "blueberry", "cherry"), build a TreeMap<Character, List<String>> of words grouped by their first letter.
//        Expected: {a=[apple, avocado], b=[banana, blueberry], c=[cherry]}.
//         */
//        TreeMap<Character, List<String>> fruitWords = new TreeMap<>();
//        for (String fruit : List.of("apple","avocado","banana","blueberry","cherry")){
//            fruitWords.computeIfAbsent(fruit.charAt(0),k->new ArrayList<>()).add(fruit);
//        }
//        System.out.println(fruitWords);

//        /*
//        Exercise 6. Tickets per priority (5 minutes). Count how many tickets there are for each priority and print the map.
//        Expected: {HIGH=2, LOW=2, MEDIUM=2}.
//         */
//        Map<String, Integer> priorityTypes = new TreeMap<>();
//        for (Ticket t : sampleTickets()){
//            priorityTypes.merge(t.getPriority(),1,Integer::sum);
//        }
//        System.out.println(priorityTypes);

//        /*
//        Exercise 7. Remove, then shout (5 minutes). From the sample tickets, remove every ticket open for less than 15 hours. Then build a List<String> of the remaining titles and make them upper case with replaceAll.
//        Expected: [PASSWORD RESET FAILING, PORTAL FORM ERROR, REQUEST STUCK IN APPROVAL, REPORT SHOWS OLD DATA].
//         */
//        List<Ticket> tickets = sampleTickets();
//        tickets.removeIf(t->t.getHoursOpen()<15);
//
//        List<String> titles = new ArrayList<>();
//        for (Ticket t : tickets){
//            titles.add(t.getTitle());
//        }
//        titles.replaceAll(String::toUpperCase);
//        System.out.println(titles);

        /*
        Exercise 8. A method that takes a comparator (5 minutes). Write static <T> void printSorted(List<T> items, Comparator<T> order) that sorts a copy of the list with the given comparator and prints it, without changing the original list.
        Call it twice: once sorted by title, once by hours open with the oldest first. The ids should come out as 1, 3, 2, 6, 4, 5 and then 4, 1, 3, 6, 5, 2.
         */
        printSorted(sampleTickets(),Comparator.comparing(Ticket::getTitle));
        System.out.println("---");
        printSorted(sampleTickets(),Comparator.comparingInt(Ticket::getHoursOpen).reversed());
    }

    /*
    Harder follow-up Exercise:

        Triage board. Write static <T, K> Map<K, List<T>> groupBy(Collection<? extends T> items, Function<? super T, ? extends K> key) using computeIfAbsent. Then, with no streams:

        Copy the sample tickets and removeIf the closed ones.
        Group the rest by assignee using your groupBy.
        Sort each group by priority rank, then by hours open with the oldest first.
        Use merge to total the hours per assignee.
        Print the assignees ordered by total hours descending, then name ascending.

        Expected output:

        alice (80h): 1, 3
        carol (80h): 4
        bob (12h): 5

      The alice/carol tie checks your second sort key. The hard part is sorting the Map.Entry objects. Look at Map.Entry.comparingByValue(...) and watch for a type-inference problem when you chain .reversed() on it.
     */
}