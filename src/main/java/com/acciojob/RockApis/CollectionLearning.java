package com.acciojob.RockApis;

import java.util.*;

public class CollectionLearning {
    public static void main(String[] args) {
//
//            Collection<Integer> li= new PriorityQueue<>();
//    li.iterator() ;
//    while(li.iterator().hasNext()){
//        System.out.println(li.iterator().next());
        List<Integer> numbers=new ArrayList<>();
        numbers.add(1);
            numbers.add(2);
            numbers.add(3);
            numbers.add(4);
            ListIterator<Integer> listiterator=numbers.listIterator();
         while(listiterator.hasNext()){
             System.out.println(listiterator.next());
             Map<Integer,Integer> map=new HashMap<>();
         }

}


    }

