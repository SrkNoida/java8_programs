package org.example.java8;

import java.util.*;
import java.util.stream.Collectors;

public class StreamExamples {
    public static void main(String arg[]){

        List<Product> list = new ArrayList();

        list.add(new Product(1, 2000.00, "A", "Noida"));
        list.add(new Product(2, 3000.00, "B", "Gurgaon"));
        list.add(new Product(3, 4000.00, "C", "New delhi"));

        List<Product2> list2 = new ArrayList();

        list2.add(new Product2(1, 2000.00, "A", "Noida"));
        list2.add(new Product2(2, 3000.00, "B", "Gurgaon"));
        list2.add(new Product2(3, 4000.00, "C", "New delhi"));

        //Filter based on condition -
        List<String> prodList = list.stream().filter(p->p.price>2000 && p.id>1).map(p->p.price+" "+p.name).collect(Collectors.toList());
        System.out.println(prodList);

        //Convert into Set -
        Set<Double> prodSet = list.stream().filter(p->p.price>2000).map(p->p.price).collect(Collectors.toSet());
        System.out.println(prodSet);

        //Convert into Map -
        Map<Integer, String> prodMap = list.stream().collect(Collectors.toMap(p->p.id, p->p.city));
        System.out.println(prodMap);

        //Summing price-
        Double totalPrice = list.stream().collect(Collectors.summingDouble(p->p.price));
        System.out.println("Total Price is : "+totalPrice);

        //Average price-
        Double avgPrice = list.stream().collect(Collectors.averagingDouble(p->p.price));
        System.out.println("Average price is : "+avgPrice);

        //Counting-
        Long count = list.stream().filter(p->p.price>2000).collect(Collectors.counting());
        System.out.println("Total Count is : "+count);

        //Order -
        list.stream().forEachOrdered(p->System.out.println("Order by city : "+p.city));

        //Max/min
        Product2 maxPriceProduct = list2.stream().max((p1,p2)->p1.price>p2.price?1:-1).get();
        System.out.println("Max Price Product details : "+maxPriceProduct);

        //comprator-
        List<Product2> ascSort = list2.stream().sorted(Comparator.comparingInt(Product2::getId)).collect(Collectors.toList());
        System.out.println(ascSort);

        List<Product2> descSort = list2.stream().sorted(Comparator.comparingInt(Product2::getId).reversed()).collect(Collectors.toList());
        System.out.println(descSort);

        List<Product2> sortByName = list2.stream().sorted(Comparator.comparing(Product2::getCity)).collect(Collectors.toList());
        System.out.println(sortByName);

    }
}
