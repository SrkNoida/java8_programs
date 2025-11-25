package org.example.java8;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamExample5 {

    public static void main(String arg[]){

        List<Product4> prodList = new ArrayList();

        prodList.add(new Product4(111, 1000.00, "Prod1", "City1"));
        prodList.add(new Product4(222, 2000.00, "prod2", "city2"));
        prodList.add(new Product4(333, 3000.00, "prod3", "city3"));

        // Note- if we use map for operation on record than we take as String type other than take object type.
        List<Product4> list = prodList.stream().filter(p->p.price<3000.00).collect(Collectors.toList());
        System.out.println(list);

        List<String> modifyList = prodList.stream().map(p->p.name+" "+p.city).collect(Collectors.toList());
        System.out.println(modifyList);

        //convert into set-
        Set<Product4> set = prodList.stream().filter(p->p.id>111).collect(Collectors.toSet());
        System.out.println(set);

        //convert into map -
        Map<Integer, String> mapData = prodList.stream().collect(Collectors.toMap(p->p.id, p->p.name));
        System.out.println(mapData);

        //Even Number -
        List<Integer> number = Arrays.asList(1,2,3,4,5,6);
        List<Integer> even = number.stream().filter(num->num%2 == 0).collect(Collectors.toList());
        System.out.println(even);

        //if even than add+2 or odd than add+1 -
        List<Integer> evenOrOddNum = number.stream().map(p->p%2==0 ? p+2:p+1).collect(Collectors.toList());
        System.out.println(evenOrOddNum);

        //Summing -
        Double summingNumber = prodList.stream().collect(Collectors.summingDouble(p->p.price));
        System.out.println(summingNumber);

        //max/min -
        Product4 maxValue = prodList.stream().max((p1,p2)->p1.price>p2.price?1:-1).get();
        System.out.println(maxValue);

        Product4 minValue = prodList.stream().min((p1,p2)->p1.price>p2.price?1:-1).get();
        System.out.println(minValue);

        // Asc order using comperator -
        List<Product4> ascList = prodList.stream().sorted(Comparator.comparingInt(Product4::getId)).collect(Collectors.toList());
        System.out.println(ascList);

        // Desc Order -
        List<Product4> descList = prodList.stream().sorted(Comparator.comparing(Product4::getName)).collect(Collectors.toList());
        System.out.println(descList);

        // Max Occurance-

        String input = "ShrikantVishwakarma";
        Map<String, Long> maxOccurance = Arrays.stream(input.split("")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
        System.out.println(maxOccurance);




    }
}
