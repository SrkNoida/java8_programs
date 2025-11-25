package org.example.java8;

import java.util.*;
import java.util.stream.Collectors;

public class StreamExample3 {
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
        List<String> listName = list2.stream().filter(p->p.price>2000.00).map(p->p.price+" "+p.name).collect(Collectors.toList());
        System.out.println(listName);

        //convert into set-

        Set<String> setName = list2.stream().filter(p->p.price<4000.00).map(p->p.price+""+p.name).collect(Collectors.toSet());
        System.out.println(setName);

        //Convert into Map-
        Map<String, Integer> mapName = list2.stream().collect(Collectors.toMap(p->p.name,p->p.id));
        System.out.println(mapName);

        //Sum of all price -

        Double totalPrice = list2.stream().collect(Collectors.summingDouble(p->p.price));
        System.out.println(totalPrice);

        //Averag Price -

        Double avgPrice = list2.stream().collect(Collectors.averagingDouble(p->p.price));
        System.out.println(avgPrice);

        //Counting -

        Long count = list2.stream().filter(p->p.price>2000.00).collect(Collectors.counting());
        System.out.println(count);

        // Order -

        list2.stream().forEachOrdered(p->System.out.println(p.city));

        //Max/min -

        Product2 maxProd = list2.stream().max((p1,p2)->p1.price>p2.price?1:-1).get();
        System.out.println(maxProd);

        //Comprator -

        List<Product2> ascList = list2.stream().sorted(Comparator.comparingInt(Product2::getId)).collect(Collectors.toList());
        System.out.println(ascList);

        List<Product2> descList = list2.stream().sorted(Comparator.comparingInt(Product2::getId).reversed()).collect(Collectors.toList());
        System.out.println(descList);


    }
}
