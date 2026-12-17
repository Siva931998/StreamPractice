package com.program.java.begginer;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StreamBeginnerPractice2 {

    public static void main(String[] args) {
        // Q11. Find Numbers Ending with Digit 5
        List<Integer> numbers11 = Arrays.asList(15, 25, 30, 45, 60, 75);

        List<Integer> result11 = numbers11.stream()
                .filter(x -> x % 10 == 5)
                .collect(Collectors.toList());

        System.out.println("Q11: " + result11);


        // Q12. Remove Duplicate Strings
        List<String> strings12 = Arrays.asList("Java", "Python", "Java", "Spring", "Python");

        List<String> result12 = strings12.stream()
                .distinct()
                .collect(Collectors.toList());

        System.out.println("Q12: " + result12);


        // Q13. Sort Strings Alphabetically
        List<String> strings13 = Arrays.asList("Banana", "Apple", "Mango", "Cherry");

        List<String> result13 = strings13.stream()
                .sorted(Comparator.naturalOrder())
                .collect(Collectors.toList());

        System.out.println("Q13: " + result13);


        // Q14. Find the First Number Greater Than 10
        List<Integer> numbers14 = Arrays.asList(4, 8, 15, 16, 23, 42);

        Optional<Integer> result14 = numbers14.stream()
                .filter(x -> x > 10)
                .findFirst();

        System.out.println("Q14: " + result14.orElse(-1));


        // Q15. Find the Sum of Even Numbers
        List<Integer> numbers15 = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);

        int result15 = numbers15.stream()
                .filter(x -> x % 2 == 0)
                .mapToInt(x -> x)
                .sum();

        System.out.println("Q15: " + result15);


        // Q16. Find the Average of Numbers
        List<Integer> numbers16 = Arrays.asList(10, 20, 30, 40, 50);

        double result16 = numbers16.stream()
                .mapToInt(x -> x)
                .average()
                .orElse(0.0);

        System.out.println("Q16: " + result16);


        // Q17. Find Strings Containing "a" (Case-Sensitive)
        List<String> strings17 = Arrays.asList("Java", "Python", "React", "Spring", "Angular");

        List<String> result17 = strings17.stream()
                .filter(x -> x.contains("a"))
                .collect(Collectors.toList());

        System.out.println("Q17: " + result17);


        // Q18. Skip the First 3 Numbers
        List<Integer> numbers18 = Arrays.asList(10, 20, 30, 40, 50, 60);

        List<Integer> result18 = numbers18.stream()
                .skip(3)
                .collect(Collectors.toList());

        System.out.println("Q18: " + result18);


        // Q19. Get the First 3 Numbers
        List<Integer> numbers19 = Arrays.asList(10, 20, 30, 40, 50, 60);

        List<Integer> result19 = numbers19.stream()
                .limit(3)
                .collect(Collectors.toList());

        System.out.println("Q19: " + result19);


        // Q20. Find the Longest String
        List<String> strings20 = Arrays.asList("Java", "SpringBoot", "SQL", "Hibernate");

        Optional<String> result20 = strings20.stream()
                .max(Comparator.comparingInt(x -> x.length()));

        System.out.println("Q20: " + result20.orElse("Not found"));
    }
}
