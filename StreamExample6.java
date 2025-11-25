package org.example.java8;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamExample6 {

    public static void main(String arg[]) {

        List<Product4> prodList = new ArrayList<Product4>();

        prodList.add(new Product4(111, 1000.00, "prod1", "city1"));
        prodList.add(new Product4(222, 2000.00, "prod2", "city2"));
        prodList.add(new Product4(333, 3000.00, "prod3", "city3"));

        // Note- if we use map for operation on record than we take as String type other than take object type.

        List<Product4> list = prodList.stream().filter(i->i.id>111).collect(Collectors.toList());
        System.out.println("filter List: "+list);

        //convert into set -
        Set<Product4> convertIntoSet = prodList.stream().collect(Collectors.toSet());
        System.out.println("Convert into set : " +convertIntoSet);

        //convert into Map -
        Map<Double, String> convertIntoMap = prodList.stream().collect(Collectors.toMap(i->i.price, i->i.name));
        System.out.println("convert into map : "+convertIntoMap);

        //Even Number -
        List<Integer> numbers = Arrays.asList(1,2,3,4,5,6);
        List<Integer> evenNum = numbers.stream().filter(p->p%2==0).collect(Collectors.toList());
        System.out.println("Even Numbers are : "+evenNum);

        //if even than add+2 or odd than add+1 -
        List<Integer> evenOrOddNum = numbers.stream().map(p->p%2==0 ? p+2 : p+1).collect(Collectors.toList());
        System.out.println("evenOrOddNum is : "+evenOrOddNum);

        //max/min -
        Product4 maxPrice = prodList.stream().max((p1,p2)->p1.price>p2.price?1:-1).get();
        System.out.println("max price value is : "+maxPrice);

        //asc order using comprator sort by Id -
        List<Product4> ascList = prodList.stream().sorted(Comparator.comparingInt(Product4::getId)).collect(Collectors.toList());
        System.out.println("assending order : "+ascList);

        //find max Occurance word-
        String input = "ShrikantVishwakarma";
        Map<String, Long> maxOccurance = Arrays.stream(input.split("")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(maxOccurance);



    }
}
