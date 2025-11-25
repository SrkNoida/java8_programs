package org.example.java8;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class DistinguesNumber {

    public static void main(String arg[]){
        List<Integer> list = List.of(1,2,3,3,4,7,7,9);
        Set<Integer> num = list.stream().collect(Collectors.toSet());
        System.out.println("Unique numbers are : "+num);
    }


   /* public static void main(String arg[]){
        List<Integer> list = List.of(1,2,2,3,3,4,5,6,6,7);
        Set<Integer> num = list.stream().collect(Collectors.toSet());
        System.out.println("Distingeous Number are : "+num);
    }*/
}
