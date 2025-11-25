package org.example.java8;

import java.util.*;
import java.util.stream.Collectors;

public class StreamExample4 {

    public static void main(String arg[]){

        List<Product4> prodList = new ArrayList<Product4>();

        prodList.add(new Product4(111, 1000.00, "ABC", "City1"));
        prodList.add(new Product4(222, 2000.00, "PQR", "City2"));
        prodList.add(new Product4(333, 3000.00, "LMN", "City3"));


        // Note- if we use map for operation on record than we take as String type other than take object type.
        List<Product4> list = prodList.stream().filter(p->p.id>111 & p.price>1000.00).collect(Collectors.toList());
        System.out.println(list);

        List<String> mapList = prodList.stream().filter(p->p.id>111 & p.price>1000.00).map(p->p.name+" "+p.city+" "+p.price).collect(Collectors.toList());
        System.out.println(mapList);

        //convert into set-

        Set<String> set = prodList.stream().filter(p->p.price>1000.00).map(p->p.name).collect(Collectors.toSet());
        System.out.println(set);

        Set<Product4> set2 = prodList.stream().filter(p->p.id>111).collect(Collectors.toSet());
        System.out.println(set2);

        //convert into map-
        Map<Integer, String> prodMap = prodList.stream().collect(Collectors.toMap(p->p.id, p->p.name));
        System.out.println(prodMap);

        //even number-
        List<Integer> arr = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        List<Integer> even = arr.stream().filter(p->p%2==0).collect(Collectors.toList());
        System.out.println(even);

        //summing-
        Double summing = prodList.stream().collect(Collectors.summingDouble(p->p.price));
        System.out.println(summing);

        //Averaging-

        Double avg= prodList.stream().collect(Collectors.averagingDouble(p->p.price));
        System.out.println(avg);

        //counting-

        Long count = prodList.stream().filter(p->p.id>111).collect(Collectors.counting());
        System.out.println(count);

        //min/max-

        Product4 max = prodList.stream().max((p1,p2)->p1.price>p2.price?1:-1).get();
        System.out.println(max);

        //min/max-

        Product4 min = prodList.stream().min((p1,p2)->p1.price>p2.price?1:-1).get();
        System.out.println(min);

        //asc order using comprator sort by Id -
        List<Product4> ascList = prodList.stream().sorted(Comparator.comparingInt(Product4::getId)).collect(Collectors.toList());
        System.out.println(ascList);

        //desc order using comprator sort by Id-
        List<Product4> descList = prodList.stream().sorted(Comparator.comparingInt(Product4::getId).reversed()).collect(Collectors.toList());
        System.out.println(descList);

        //order using comprator sort by name-
        List<Product4> sortByName = prodList.stream().sorted(Comparator.comparing(Product4::getName)).collect(Collectors.toList());
        System.out.println(sortByName);

        //if num is even than add+2 or odd than add+1

        List<Integer> number = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        List<Integer> modifiedNumber = number.stream().map(num->num%2==0 ? num+2 : num+1).collect(Collectors.toList());
        System.out.println(modifiedNumber);

    }
}
