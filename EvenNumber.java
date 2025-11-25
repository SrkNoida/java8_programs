package org.example.java8;

import java.util.ArrayList;
import java.util.List;

public class EvenNumber {

   /* public static void main(String arg[]){
        List<Integer> arr = List.of(1,3,2,5,4,7,9,10,7);
        List<Integer> even = arr.stream().reduce(new ArrayList<Integer>(),
                (a,b)->{
            if(b%2==0)
                a.add(b);
            return a;
                },
                (a,b)->{
                    a.addAll(b);
                    return a;
                });
        System.out.println(even);
    }*/

   public static void main(String arg[]){

       List<Integer> arr = List.of(1,2,3,4,5,6,7,8,9,10);
       List<Integer> evenNums = arr.stream().reduce(new ArrayList<>(),
               (a,b)->{
                        if(b%2==0)
                            a.add(b);
                            return a;
               },
               (a,b)->{
                        a.addAll(b);
                        return a;
               });
       System.out.println(evenNums);

    }
}
