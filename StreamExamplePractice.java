package org.example.java8;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamExamplePractice {

    public static void main(String arg[]){

        List<Product4> prodList = new ArrayList<Product4>();

        prodList.add(new Product4(111, 1000.00, "ABC", "City1"));
        prodList.add(new Product4(222, 2000.00, "PQR", "City2"));
        prodList.add(new Product4(333, 3000.00, "LMN", "City3"));

        // Note- if we use map for operation on record than we take as String type other than take object type.

        //based on conditions-
        List<Product4> filterList = prodList.stream().filter(p->p.id>111).collect(Collectors.toList());
        System.out.println(filterList);

        //using map for operation on elements-
        List<String> mapList = prodList.stream().map(p->p.price+" "+p.name+" "+p.city).collect(Collectors.toList());
        System.out.println(mapList);

        //convert into set-
        Set<Product4> set = prodList.stream().filter(p->p.id>111).collect(Collectors.toSet());
        System.out.println(set);

        //convert into map-
        Map<Integer, String> map = prodList.stream().collect(Collectors.toMap(p->p.id, p->p.name));
        System.out.println(map);

        //even number-
        List<Integer> arr = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        List<Integer> evenNumber = arr.stream().filter(p->p%2==0).collect(Collectors.toList());
        System.out.println(evenNumber);

        //Summing-
        Double sumPrice = prodList.stream().collect(Collectors.summingDouble(p->p.price));
        System.out.println(sumPrice);

        //Average-
        Double avgPrice = prodList.stream().collect(Collectors.averagingDouble(p->p.price));
        System.out.println(avgPrice);

        //Count-
        Long counRecord = prodList.stream().filter(p->p.id>111).collect(Collectors.counting());
        System.out.println(counRecord);

        //Min/Max-
        Product4 maxValue = prodList.stream().max((p1,p2)->p1.price>p2.price?1:-1).get();
        System.out.println(maxValue);

        Product4 minValue = prodList.stream().min((p1,p2)->p1.price>p2.price?1:-1).get();
        System.out.println(minValue);

        //asc order using comprator sort by Id -
        List<Product4> ascList = prodList.stream().sorted(Comparator.comparingInt(Product4::getId)).collect(Collectors.toList());
        System.out.println(ascList);

        //desc order using comprator sort by id-
        List<Product4> descList = prodList.stream().sorted(Comparator.comparingInt(Product4::getId).reversed()).collect(Collectors.toList());
        System.out.println(descList);

        //desc order using comprator sort by name-
        List<Product4> sortByName = prodList.stream().sorted(Comparator.comparing(Product4::getName)).collect(Collectors.toList());
        System.out.println(sortByName);

        //find max Occurance word-
         String input = "ShrikantVishwakarma";
         Map<String, Long> maxOccurance = Arrays.stream(input.split("")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
         System.out.println(maxOccurance);


    }
}
