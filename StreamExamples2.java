package org.example.java8;

import java.util.*;
import java.util.stream.Collectors;

public class StreamExamples2 {

    public static void main(String arg[]){

        List<Product> list = new ArrayList();

        list.add(new Product(1, 2000.00, "A", "Noida"));
        list.add(new Product(2, 3000.00,"B", "Gurgaon"));
        list.add(new Product(3,4000.00, "C", "New delhi"));

        List<Product2> list2 = new ArrayList();

        list2.add(new Product2(1, 2000.00, "A", "Noida"));
        list2.add(new Product2(2, 3000.00,"B", "Gurgaon"));
        list2.add(new Product2(3,4000.00, "C", "New delhi"));

        //Filter based on condition -
        List<String> filterRecords = list.stream().filter(p->p.price>2000.00).map(p->p.price+ " "+p.name).collect(Collectors.toList());
        System.out.println(filterRecords);

        //Convert into Set -
        Set<Double> setRecords = list.stream().filter(p->p.price>2000.00).map(p->p.price).collect(Collectors.toSet());
        System.out.println(setRecords);

        //Convert into Map -
        Map<String, Double> mapRecords = list.stream().collect(Collectors.toMap(p->p.name, p->p.price));
        System.out.println(mapRecords);

        //Summing Price -
        Double totalPrice = list.stream().collect(Collectors.summingDouble(p->p.price));
        System.out.println(totalPrice);

        //Average Price -
        Double avgPrice = list.stream().collect(Collectors.averagingDouble(p->p.price));
        System.out.println(avgPrice);

        //Count price based on condition -
        Long count = list.stream().filter(p->p.price>2000.00).collect(Collectors.counting());
        System.out.println(count);

        //Order -
        list.stream().forEachOrdered(p->System.out.println(p.city));

        //Max/Min -
        Product2 maxProd = list2.stream().max((p1,p2)->p1.price>p2.price ?1:-1).get();
        System.out.println(maxProd);

        //Comprator for sorting -
        List<Product2> ascList = list2.stream().sorted(Comparator.comparing(Product2::getName)).collect(Collectors.toList());
        System.out.println(ascList);

        List<Product2> descList = list2.stream().sorted(Comparator.comparingInt(Product2::getId).reversed()).collect(Collectors.toList());
        System.out.println(descList);

    }
}
