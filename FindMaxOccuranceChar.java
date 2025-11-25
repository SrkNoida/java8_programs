package org.example.java8;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindMaxOccuranceChar {
    /*public static void main(String arg[]){
        String input = "shrikantvishwakarma";
        Map<String, Long> output = Arrays.stream(input.split("")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println(output);

        String input2 = "interview";
        Map<String, Long> output2 = Arrays.stream(input2.split("")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(input2);
    }*/

    public static void main(String arg[]){
        String input = "shrikantvishwakarma";
        Map<String, Long> output = Arrays.stream(input.split("")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(output);
    }


}
