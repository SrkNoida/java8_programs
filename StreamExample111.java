package org.example.java8;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class StreamExample111 {

    public static void main(String arg[]){

        List<Product4> prodList = new ArrayList<>();

        prodList.add(new Product4(111, 1000.0, "Name1", "City1"));
        prodList.add(new Product4(222, 2000.0, "Name2", "City2"));
        prodList.add(new Product4(333, 3000.0, "Name3", "City3"));

        List<Product4> list = prodList.stream().filter(i->i.id>111 & i.price>1000.0).collect(Collectors.toList());
        System.out.println(list);

        List<String> list2 = prodList.stream().filter(i->i.id>111 & i.price>1000.0).map(i->i.price+ " "+i.price).collect(Collectors.toList());
        System.out.println(list2);

        Set<Product4> set = prodList.stream().filter(i->i.id>111).collect(Collectors.toSet());
        System.out.println(set);

        Map<Integer,String> map = prodList.stream().collect(Collectors.toMap(i->i.id, i->i.name));
        System.out.println(map);


    }
}
