package com.program.java.begginer;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class BegginerStreamProgram {
    public static void main(String[] args){
        // Q1. Find All Odd Numbers
        List<Integer> numbers1 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        List<Integer> result1 = numbers1.stream()
                .filter(x -> x % 2 != 0)
                .collect(Collectors.toList());

        System.out.println("Q1: " + result1);


        // Q2. Find Numbers Greater Than 5
        List<Integer> numbers2 = Arrays.asList(2, 4, 6, 8, 10, 12);

        List<Integer> result2 = numbers2.stream()
                .filter(x -> x > 5)
                .collect(Collectors.toList());

        System.out.println("Q2: " + result2);


        // Q3. Convert Strings to Lowercase
        List<String> words3 = Arrays.asList("JAVA", "SPRING", "HIBERNATE");

        List<String> result3 = words3.stream()
                .map(x -> x.toLowerCase())
                .collect(Collectors.toList());

        System.out.println("Q3: " + result3);


        // Q4. Find the Square of Each Number
        List<Integer> numbers4 = Arrays.asList(1, 2, 3, 4, 5);

        List<Integer> result4 = numbers4.stream()
                .map(x -> x * x)
                .collect(Collectors.toList());

        System.out.println("Q4: " + result4);


        // Q5. Find Strings Starting with "A"
        List<String> words5 = Arrays.asList(
                "Apple", "Banana", "Avocado", "Mango", "Apricot");

        List<String> result5 = words5.stream()
                .filter(x -> x.startsWith("A"))
                .collect(Collectors.toList());

        System.out.println("Q5: " + result5);


        // Q6. Count Even Numbers
        List<Integer> numbers6 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);

        long result6 = numbers6.stream()
                .filter(x -> x % 2 == 0)
                .count();

        System.out.println("Q6: " + result6);


        // Q7. Find the Length of Each String
        List<String> words7 = Arrays.asList("Java", "Python", "Spring");

        List<Integer> result7 = words7.stream()
                .map(x -> x.length())
                .collect(Collectors.toList());

        System.out.println("Q7: " + result7);


        // Q8. Find Numbers Divisible by 3
        List<Integer> numbers8 = Arrays.asList(3, 5, 9, 12, 15, 22, 27);

        List<Integer> result8 = numbers8.stream()
                .filter(x -> x % 3 == 0)
                .collect(Collectors.toList());

        System.out.println("Q8: " + result8);


        // Q9. Find the Minimum Number
        List<Integer> numbers9 = Arrays.asList(45, 12, 67, 3, 89, 23);

        Optional<Integer> result9 = numbers9.stream()
                .min(Comparator.naturalOrder());

        System.out.println("Q9: " + result9.orElse(-1));


        // Q10. Check Whether All Numbers Are Positive
        List<Integer> numbers10 = Arrays.asList(2, 4, 6, 8, 10);

        boolean result10 = numbers10.stream()
                .allMatch(x -> x > 0);

        System.out.println("Q10: " + result10);
    }
}
