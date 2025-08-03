package LambdaAndFunctionalInterface;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.*;
import java.util.stream.Collectors;

public class LambdaAndFunctionalInterface {

    public static void main(String[] args) {

        /**
         * 1.Problem: Given a list of strings, use a Predicate<String> and lambda to filter and return only those strings that start with a vowel.
         */
        List<String> words = Arrays.asList("apple", "banana", "orange", "umbrella", "car", "Egg", "Ink");

        // Define the Predicate using a lambda
        Predicate<String> startsWithVowel = s -> {
            char firstChar = Character.toLowerCase(s.charAt(0));
            return firstChar == 'a' || firstChar == 'e' || firstChar == 'i' || firstChar == 'o' || firstChar == 'u';
        };

        // Filter using Stream and Predicate
        List<String> filtered = words.stream()
                .filter(startsWithVowel)
                .collect(Collectors.toList());


        /**
         * Problem: Implement a method that accepts a list of integers and a Function<Integer, Integer> and returns a list with the function applied.
         * find square of each
         */
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6);
        Function<Integer,Integer> fn = x->x*x;

        List<Integer> squaredNumbers = numbers.stream().map(fn).collect(Collectors.toList());
        System.out.println(squaredNumbers);


        /**
         * Problem: Write a method that takes a list of names and a Consumer<String> and applies the consumer to each name.
         * Use a lambda to print: "Name: <name>"
         */
        List<String> names = Arrays.asList("Parantak","Harsh","Abhishek","Pratam","Pranav");
        Consumer<String> printName = name-> System.out.println("Name : " + name);
        names.stream().forEach(printName);


        /**
         * Use a Supplier<Integer> and lambda to generate a list of 5 random integers between 1 and 100.
         */

        Supplier<List<Integer>> random = ()-> {
            List<Integer> randomNumbers = new ArrayList<>();
            for(int i=0;i<5;i++){
                randomNumbers.add((int)Math.random()*100);
            }
            return randomNumbers;
        };

        random.get();

        /**
         * Problem: Given a list of integers, apply the following using lambda and method references:
         * Filter even numbers (Predicate)
         * Square each (Function)
         * Print (Consumer)
         */

        List<Integer> nums = Arrays.asList(4,7,9,3,7,11,3,5,7,3,6,4,4,8);
        nums.stream()
                .filter(x->x%2==0)
                .map(x->x*x)
                .forEach(System.out::println);
    }
}
