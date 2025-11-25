package org.example.java8;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamExamplePractice2 {

    public static void main(String arg[]){

        List<Product4> prodList = new ArrayList<Product4>();

        prodList.add(new Product4(111, 1000.00, "ABC", "City1"));
        prodList.add(new Product4(222, 2000.00, "PQR", "City2"));
        prodList.add(new Product4(333, 3000.00, "LMN", "City3"));

        //based on conditions-
        List<Product4> conList = prodList.stream().filter(p->p.id>111).collect(Collectors.toList());
        System.out.println(conList);

        //Apply operation on map-
        List<String> opList = prodList.stream().map(p->p.price+" "+p.name).collect(Collectors.toList());
        System.out.println(opList);

        //convert into set-
        Set<Product4> convertSet = prodList.stream().filter(p->p.id>222).collect(Collectors.toSet());
        System.out.println(convertSet);

        //convert into map-
        Map<Integer, String> convertMap = prodList.stream().collect(Collectors.toMap(p->p.id, p->p.name));
        System.out.println("Converted into map "+convertMap);

        //even number-
        List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        List<Integer> evenNumers = list.stream().filter(num->num%2==0).collect(Collectors.toList());
        System.out.println(evenNumers);

        //Summing-
        Double summation = prodList.stream().collect(Collectors.summingDouble(p->p.price));
        System.out.println(summation);

        //Average-
        Double average = prodList.stream().collect(Collectors.averagingDouble(p->p.price));
        System.out.println(average);

        //Count-
        Long count = prodList.stream().filter(p->p.id>111).collect(Collectors.counting());
        System.out.println(count);

        //min/max-
        Product4 maxValue = prodList.stream().max((p1,p2)->p1.id>p2.id?1:-1).get();
        System.out.println(maxValue);

        //asc order using comprator sort by Id -
        List<Product4> ascList = prodList.stream().sorted(Comparator.comparingInt(Product4::getId)).collect(Collectors.toList());
        System.out.println(ascList);

        //asc order using comprator sort by name -
        List<Product4> ascByName = prodList.stream().sorted(Comparator.comparing(Product4::getName)).collect(Collectors.toList());
        System.out.println(ascByName);

        //desc order using comprator sort by Id -
        List<Product4> descList = prodList.stream().sorted(Comparator.comparingInt(Product4::getId).reversed()).collect(Collectors.toList());
        System.out.println(descList);

        //find max Occurance word-
        String input = "ShrikantVishwakarma";
        Map<String, Long> maxOccurance = Arrays.stream(input.split("")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(maxOccurance);

        String inputString = "ShrikantVishwakarma";
        Map<String, Long> maxOccure = Arrays.stream(inputString.split("")).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(maxOccure);
    }
}
